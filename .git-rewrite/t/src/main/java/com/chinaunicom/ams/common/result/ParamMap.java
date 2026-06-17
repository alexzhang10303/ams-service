package com.chinaunicom.ams.common.result;

import com.chinaunicom.ams.common.constant.DatetimePattern;
import com.chinaunicom.ams.common.exception.ParamException;
import com.chinaunicom.ams.common.util.DateUtil;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 */
public class ParamMap<K, V> extends HashMap<K, V> {

    public Integer getIntegerValue(String key) {
        if (super.get(key) != null) {
            return Integer.parseInt(super.get(key).toString());
        } else {
            return null;
        }
    }

    public Long getLongValue(String key) {
        if (super.get(key) != null) {
            return Long.parseLong(super.get(key).toString());
        }
        return null;
    }

    public Boolean getBooleanValue(String key) {
        if (super.get(key) != null) {
            return Boolean.valueOf(super.get(key).toString());
        }
        return null;
    }

    public Double getDoubleValue(String key) {
        if (super.get(key) != null)
            return (Double) super.get(key);
        return null;
    }

    public BigDecimal getBigDecimalValue(String key) {
        if (super.get(key) != null)
            return new BigDecimal(super.get(key).toString());
        else
            return null;
    }

    public String getStringValue(String key) {
        if (super.get(key) != null)
            return (String) super.get(key);
        return null;
    }

    public List getListValue(String key) {
        if (super.get(key) != null)
            return (List) super.get(key);
        return null;
    }

    public Map getMapValue(String key) {
        if (super.get(key) != null)
            return (Map) super.get(key);
        return null;
    }

    public Timestamp getTimestampValue(String key) {
        if (super.get(key) != null) {
            Timestamp time = (Timestamp) super.get(key);
            return time;
        } else
            return null;
    }

    public Date getDateValue(String key) {
        if (super.get(key) != null) {
            Date date = (Date) super.get(key);
            return date;
        }
        return null;
    }

    public LocalDateTime getLocalDateTimeValue(String key) {
        if (super.get(key) != null) {
            Date date = (Date) super.get(key);
            return DateUtil.formatDateToLocalDateTime(date);
        }
        return null;
    }

    public LocalDate getLocalDateValue(String key) {
        if (super.get(key) != null) {
            Date date = (Date) super.get(key);
            return DateUtil.formatDateToLocalDate(date);
        }
        return null;
    }

    public String getLocalDateValueToString(String key, DatetimePattern pattern) {
        if (super.get(key) != null) {
            LocalDate localDateValue = getLocalDateValue(key);
            return DateUtil.formatDateToString(pattern, localDateValue);
        }
        return null;
    }

    public String getLocalDateTimeValueToString(String key, DatetimePattern pattern) {
        if (super.get(key) != null) {
            LocalDateTime localDateTimeValue = getLocalDateTimeValue(key);
            return DateUtil.formatDateTimeToString(pattern, localDateTimeValue);
        }
        return null;
    }

    public String getDateValueToString(String key, DatetimePattern pattern) {
        if (super.get(key) != null) {
            Date date = getDateValue(key);
            return DateUtil.formatDateToLocalDateTimeString(date, pattern);
        }
        return null;
    }


    public String getTimestampValueToString(String key, DatetimePattern pattern) {
        Timestamp timestamp = getTimestampValue(key);
        if (timestamp != null)
            return DateUtil.formatDateToLocalDateTimeString(timestamp, pattern);
        else
            return "";
    }

    public String getObjectToString(String key) {
        Object o = super.get(key);
        if (o instanceof Integer) {
            return Integer.toString((Integer) o);
        } else if (o instanceof Long) {
            return Long.toString((Long) o);
        } else if (o instanceof Double) {
            return Double.toString((Double) o);
        } else if (o instanceof BigDecimal) {
            return o.toString();
        } else if (o instanceof Timestamp) {
            return getTimestampValueToString(key, DatetimePattern.CHINA_FORMAT_DATETIME1);
        } else if (o instanceof Date) {
            return getDateValueToString(key, DatetimePattern.CHINA_FORMAT_DATETIME1);
        } else if (o instanceof String) {
            return (String) o;
        } else if (o instanceof LocalDate) {
            return getLocalDateValueToString(key, DatetimePattern.CHINA_FORMAT_DATETIME1);
        } else if (o instanceof LocalDateTime) {
            return getLocalDateTimeValueToString(key, DatetimePattern.CHINA_FORMAT_DATETIME1);
        }
        return "";
    }

    public boolean checkParms(String... cols) throws ParamException {
        List<String> missCols = new ArrayList<>((int) (cols.length / 0.75 + 1));
        for (int index = 1; index <= cols.length; index++) {
            String col = cols[index - 1];
            Object value = this.get(col);
            if (value == null) {
                missCols.add(String.valueOf(index));
            } else {
                if (value instanceof String) {
                    if (((String) value).length() == 0) {
                        missCols.add(String.valueOf(index));
                    }
                }
            }
        }
        if (missCols.size() > 0) {
            throw new ParamException("缺少第[" + String.join(", ", missCols) + "]个必要参数！");
        }
        return true;
    }

}
