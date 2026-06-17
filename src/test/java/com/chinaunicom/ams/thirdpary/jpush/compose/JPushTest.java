package com.chinaunicom.ams.thirdpary.jpush.compose;

import com.chinaunicom.ams.AmsApplication;
import junit.framework.TestCase;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * @description:
 * @date: 2021-06-06 16:51
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration(classes = {AmsApplication.class})
public class JPushTest extends TestCase {

    @Resource
    private JPush jPush;

    @Test
    public void sendAlertTest() {
        jPush.sendAndroidAlert("140fe1da9e793443a2b", "Test", "aaaa", null);
        jPush.sendIosAlert("140fe1da9e793443a2b", "aaaa", null);
    }
}