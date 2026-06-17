package com.chinaunicom.ams.common.util;

import com.aliyun.oss.*;
import com.aliyun.oss.model.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.List;

/**
 * @description: Oss工具类
 * @date: 2021-04-13 11:00
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Slf4j
@Component
public class OssUtil {

    @Resource
    private OSSClient ossClient;


    /**
     * 检查远程文件是否存在
     *
     * @param bucketName     bucket名称
     * @param remoteFilePath 远程文件路径
     * @return
     */
    public boolean checkFileExists(String bucketName, String remoteFilePath) {
        return ossClient.doesObjectExist(bucketName, remoteFilePath);
    }


    /**
     * 上传文件流到Oss
     *
     * @param bucketName      bucket名称
     * @param remoteFilePath  远程文件路径
     * @param inputStream     文件流
     * @param needCloseStream 是否需要关闭文件流
     * @return
     */
    public boolean uploadFileInputStream(String bucketName, String remoteFilePath, InputStream inputStream, boolean needCloseStream) {
        try {
            ossClient.putObject(bucketName, remoteFilePath, inputStream);
            return true;
        } catch (OSSException | ClientException e) {
            return false;
        } finally {
            if (needCloseStream) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    log.error("上传oss文件流，上传后关闭文件流失败");
                }
            }
        }
    }

    /**
     * 简单上传文件
     *
     * @param bucketName     bucket名称
     * @param remoteFilePath 远程文件路径
     * @param file           上传的文件
     */
    public void uploadFile(String bucketName, String remoteFilePath, File file) {
        ossClient.putObject(bucketName, remoteFilePath, file);
    }

    /**
     * 下载文件流：流使用完需要关闭
     *
     * @param bucketName     bucket名称
     * @param remoteFilePath 远程文件路径
     * @return
     */
    public InputStream downloadFile(String bucketName, String remoteFilePath) {
        OSSObject ossObject = ossClient.getObject(bucketName, remoteFilePath);
        if (null != ossObject) {
            return ossObject.getObjectContent();
        }
        return null;
    }


    public byte[] downloadFileBytes(String bucketName, String remoteFilePath) {
        OSSObject ossObject = ossClient.getObject(bucketName, remoteFilePath);
        if (null != ossObject) {
            InputStream objectContent = ossObject.getObjectContent();
            ByteArrayOutputStream arrayOutputStream = new ByteArrayOutputStream();
            try {
                int ch;
                while ((ch = objectContent.read()) != -1) {
                    arrayOutputStream.write(ch);
                }
                return arrayOutputStream.toByteArray();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                try {
                    arrayOutputStream.close();
                    ossObject.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return new byte[]{};
    }

    public static void main(String[] args) throws IOException {
        OSSClient ossClient = (OSSClient) new OSSClientBuilder().build("oss-cn-huhehaote-nebula-1.aliyuncs.com",
                "YOUR_ALIYUN_OSS_ACCESS_ID", "YOUR_ALIYUN_OSS_ACCESS_KEY");
//        GeneratePresignedUrlRequest request = new GeneratePresignedUrlRequest("ams-face",
//                "FaceBasic/32052019710815082820210518232450-ffi.png", HttpMethod.GET);
//        LocalDateTime localDateTime = LocalDateTime.now();
//        localDateTime.plusSeconds(10000);
//        Date expiration = Date.from(localDateTime.toInstant(ZoneOffset.ofHours(8)));
//        request.setExpiration(expiration);
//        URL URL = ossClient.generatePresignedUrl("ams-face", "FaceBasic/32052019710815082820210518232450-ffi.png", expiration);
//        InputStream inputStream = URL.openStream();
//        System.out.println(inputStream.available());
//        byte[] bytes = FileUtil.readInputStreamToByte(inputStream);
//        inputStream.close();
        byte[] bytes = null;
        OSSObject ossObject = ossClient.getObject("ams-face", "FaceBasic/32052019710815082820210518232450-ffi.png");
        if (null != ossObject) {
            InputStream objectContent = ossObject.getObjectContent();
            ByteArrayOutputStream arrayOutputStream = new ByteArrayOutputStream();
            try {
                int ch;
                while ((ch = objectContent.read()) != -1) {
                    arrayOutputStream.write(ch);
                }
                bytes = arrayOutputStream.toByteArray();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                try {
                    arrayOutputStream.close();
                    ossObject.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        System.out.println(bytes.length);
        System.out.println(Base64.encodeBase64String(bytes));
    }


    /**
     * 下载文件到本地路径
     *
     * @param bucketName     bucket名称
     * @param remoteFilePath 远程文件路径
     * @param localFilePath  本地文件路径
     */
    public boolean downloadIntoLocalFile(String bucketName, String remoteFilePath, String localFilePath) {
        try {
            ossClient.getObject(new GetObjectRequest(bucketName, remoteFilePath), new File(localFilePath));
        } catch (OSSException | ClientException e) {
            log.error("下载文件失败，远程文件名{}", remoteFilePath);
            return false;
        }
        return true;
    }


    /**
     * 删除单个文件
     *
     * @param bucketName     bucket名称
     * @param remoteFilePath 远程文件路径
     */
    public void deleteFile(String bucketName, String remoteFilePath) {
        ossClient.deleteObject(bucketName, remoteFilePath);
    }

    /**
     * 批量删除文件
     *
     * @param bucketName  bucket名称
     * @param remoteFiles 远程文件路径列表
     */
    public void deleteFiles(String bucketName, List<String> remoteFiles) {
        DeleteObjectsResult deleteObjectsResult = ossClient.deleteObjects(new DeleteObjectsRequest(bucketName).withKeys(remoteFiles));
        log.info("批量删除oss文件：{}", deleteObjectsResult.getDeletedObjects());
    }


    /**
     * 生成访问的URL
     *
     * @param bucketName     bucket名称
     * @param remoteFilePath 远程文件路径
     * @param timeOut        超时时间，超过该时间则不能访问，单位为秒
     * @param process        是否旋转等，适用于图片
     * @return
     */
    public URL generatePreSignedUrl(String bucketName, String remoteFilePath, Long timeOut, String process) {
        GeneratePresignedUrlRequest request = new GeneratePresignedUrlRequest(bucketName, remoteFilePath, HttpMethod.GET);
        LocalDateTime localDateTime = LocalDateTime.now();
        localDateTime.plusSeconds(timeOut);
        Date expiration = Date.from(localDateTime.toInstant(ZoneOffset.ofHours(8)));
        request.setExpiration(expiration);
        if (StringUtils.hasLength(process)) {
            request.setProcess(process);
        }
        return ossClient.generatePresignedUrl(bucketName, remoteFilePath, expiration);
    }

}
