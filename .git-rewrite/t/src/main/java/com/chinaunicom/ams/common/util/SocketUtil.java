package com.chinaunicom.ams.common.util;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;


public class SocketUtil {
    Logger log = LoggerFactory.getLogger(SocketUtil.class);

    private static final int TIME_OUT = 60000;
    private static final String GBK = "GBK";

    private Socket socket = null;
    private BufferedInputStream reader;
    private BufferedOutputStream writer;
    private ByteBuffer bf;


    public static SocketUtil getInstance() {

        return new SocketUtil();

    }

    public synchronized String sendMessage(String ip, int port, String xml) {
        StringBuilder logBuilder = new StringBuilder()
                .append("请求时间:").append(DateUtil.getNowTimeStr()).append("\n")
                .append("请求地址:").append(ip).append("\n")
                .append("请求端口:").append(port).append("\n")
                .append("请求报文:").append(xml).append("\n");

        String response = "";
        try {
            socket = new Socket(ip, port);
            socket.setSoTimeout(TIME_OUT);
            pkgData(xml);
            response = exChange();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close();
            logBuilder.append("应答时间:").append(DateUtil.getNowTimeStr()).append("\n")
                    .append("应答报文:").append(response).append("\n");
            log.trace(logBuilder.toString());
        }

        return response;
    }

    private void pkgData(String xml) throws Exception {
        byte[] bb = xml.getBytes(GBK);
        int length = bb.length;
        bf = ByteBuffer.allocate(length);
        bf.order(ByteOrder.BIG_ENDIAN);
        bf.put(bb);
    }


    private String exChange() {

        String response = "";

        try {
            send();
            response = recieve();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return response;
    }

    private void send() throws IOException {
        this.writer = new BufferedOutputStream(this.socket.getOutputStream());
        writer.write(bf.array(), 0, bf.array().length);
        writer.flush();
    }


    private String recieve() {

        String response = "";

        try {

            this.reader = new BufferedInputStream(this.socket.getInputStream());
            byte[] head = new byte[8];
            reader.read(head);

            int bodysize = Integer.parseInt(new String(head));

            byte[] body = new byte[bodysize];

            int reads;
            int readCount = 0;
            for (; readCount < bodysize; readCount += reads) {
                reads = reader.read(body, readCount, bodysize
                        - readCount);
                if (reads < 0) {
                    break;
                }
            }


            response = new String(body, "GBK");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return response;

    }

    private void close() {
        try {

            reader.close();
            writer.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
