package com.chinaunicom.ams.common.util;

import com.chinaunicom.ams.common.constant.FileSizeUnit;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

/**
 * 文件工具类
 *
 * @author：Caozhitong. Created in 2019-03-01 09:04:38
 */
@Slf4j
public class FileUtil {

    /**
     * 将二进制流写入本地文件
     *
     * @param filePath
     * @param fileBytes
     * @throws IOException
     */
    public static void writeFile(String filePath, byte[] fileBytes) throws IOException {
        Path path = Paths.get(filePath);
        final Path parent = path.getParent();
        if (!Files.exists(parent)) {
            Files.createDirectories(parent);
        }
        Files.write(path, fileBytes);
    }

    /**
     * 格式化路径, 增加前缀或者后缀
     *
     * @param filePath 当前路径
     * @param fix      需要增加的字符串
     * @param isPre    是否为前缀：true为前缀; false为后缀
     * @return
     */
    public static String formatFilePath(String filePath, String fix, boolean isPre) {
        Assert.hasLength(fix, "文件格式化符号不能为空!");
        if (isPre) {
            if (!filePath.startsWith(fix)) {
                filePath = fix + filePath;
            }
        } else {
            if (!filePath.endsWith(fix)) {
                filePath += fix;
            }
        }
        return filePath;
    }

    /**
     * 根据文件路径读取文件为Stream
     *
     * @param filePath
     * @return
     * @throws IOException
     */
    public static InputStream readFileStream(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        return Files.newInputStream(path);
    }

    /**
     * 根据文件路径读取文件为byte数组
     *
     * @param filePath
     * @return
     * @throws IOException
     */
    public static byte[] readFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        final byte[] bytes = Files.readAllBytes(path);
        return bytes;
    }

    /**
     * 删除本地文件（夹）
     *
     * @param filePath
     * @return
     */
    public static void deleteLocalFile(String filePath) {
        Path path = Paths.get(filePath);
        // 文件不存在，直接返回成功
        if (!Files.exists(path)) {
            return;
        }
        File file = path.toFile();
        // 如果是文件夹递归删除
        if (Files.isDirectory(path)) {
            String[] fileList = file.list();
            if (null != fileList && fileList.length > 0) {
                for (String tempPath : fileList) {
                    deleteLocalFile(filePath + File.separator + tempPath);
                }
            }
        }
        file.delete();
    }

    /**
     * inputStream转为byte[]
     *
     * @param inputStream
     * @return
     * @throws IOException
     */
    public static byte[] readInputStreamToByte(InputStream inputStream) throws IOException {
        if (null == inputStream) {
            return null;
        }
        byte[] bytes = new byte[inputStream.available()];
        inputStream.read(bytes, 0, inputStream.available());
        return bytes;
    }



    /**
     * 文件大小单位转换
     *
     * @param preConvertFileSize 转换前文件大小
     * @param preConvertUnit     转换前文件单位
     * @param afterConvertUnit   转换后文件单位
     * @return
     */
    public static Long fileSizeConvert(Long preConvertFileSize, String preConvertUnit, String afterConvertUnit) {
        Long afterConvertFileSize = 0L;
        if (preConvertFileSize > 0) {
            if (preConvertUnit.equalsIgnoreCase(afterConvertUnit)) {
                return preConvertFileSize;
            }
            try {
                BigDecimal bigDecimal = new BigDecimal(String.valueOf(preConvertFileSize));
                bigDecimal = bigDecimal.multiply(new BigDecimal(FileSizeUnit.valueOf(preConvertUnit.toUpperCase()).value()))
                        .divide(new BigDecimal(FileSizeUnit.valueOf(afterConvertUnit.toUpperCase()).value()), 2, RoundingMode.UP);
                afterConvertFileSize = bigDecimal.longValue();
            } catch (IllegalArgumentException e) {
                log.error("文件大小转换失败!{}", e.getMessage());
            }
        }
        return afterConvertFileSize;
    }
}
