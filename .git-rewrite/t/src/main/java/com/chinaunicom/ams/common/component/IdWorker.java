package com.chinaunicom.ams.common.component;

import com.chinaunicom.ams.common.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@Slf4j
public class IdWorker {

    private final long workerId = StringUtils.getIntRandom(0, 1023);
    // 起始标记点，作为基准
    private final long snsEpoch = 1330328109047L;
    // 0，并发控制
    private long sequence = 0L;
    // 只允许workid的范围为：0-1023
    private final long workerIdBits = 10L;
    // 1023,1111111111,10位
    private final long maxWorkerId = -1L ^ -1L << this.workerIdBits;
    // sequence值控制在0-4095
    private final long sequenceBits = 12L;
    // 12
    private final long workerIdShift = this.sequenceBits;
    // 22
    private final long timestampLeftShift = this.sequenceBits + this.workerIdBits;
    // 4095,111111111111,12位
    private final long sequenceMask = -1L ^ -1L << this.sequenceBits;

    private long lastTimestamp = -1L;

    public synchronized long nextId() {
        long timestamp = this.timeGen();
        // 如果上一个timestamp与新产生的相等，则sequence加一(0-4095循环)，下次再使用时sequence是新值
        if (this.lastTimestamp == timestamp) {
            this.sequence = this.sequence + 1 & this.sequenceMask;
            if (this.sequence == 0) {
                timestamp = this.tilNextMillis(this.lastTimestamp);// 重新生成timestamp
            }
        } else {
            this.sequence = 0;
        }

        this.lastTimestamp = timestamp;
        // 生成的timestamp
        return timestamp - this.snsEpoch << this.timestampLeftShift | this.workerId << this.workerIdShift | this.sequence;
    }

    /**
     * 保证返回的毫秒数在参数之后
     *
     * @param lastTimestamp
     * @return
     */
    private long tilNextMillis(long lastTimestamp) {
        long timestamp = this.timeGen();
        while (timestamp <= lastTimestamp) {
            timestamp = this.timeGen();
        }
        return timestamp;
    }

    /**
     * 获得系统当前毫秒数
     *
     * @return
     */
    private long timeGen() {
        return Instant.now().toEpochMilli();
    }

    public static void main(String[] args) {
        IdWorker idWorker1 = new IdWorker();
        IdWorker idWorker2 = new IdWorker();
        IdWorker idWorker3 = new IdWorker();
        for (int i = 0; i < 10000; i++) {
            System.out.println(idWorker1.nextId());
            System.out.println(idWorker2.nextId());
            System.out.println(idWorker3.nextId());
        }
    }
}
