package com.swftcoin.swap.infrastructure.utils;

import org.springframework.util.StringUtils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class DateUtil {
    /**
     * 将当前日期转换为int类型返回;
     *
     * @param pattern
     *
     * @return
     */
    public static int getIntNowDate(String pattern) {
        Date date = new Date();
        SimpleDateFormat format = new SimpleDateFormat(pattern);
        String nowDateString = format.format(date);
        System.out.println(nowDateString);
        if (nowDateString != null) {
            return Integer.parseInt(nowDateString);
        }
        return -1;
    }

    /**
     * 当前时间转换成特定形式Date
     *
     * @param datePattern
     *
     * @return
     */
    public static Date getNowDate(String datePattern) {

        Date currentTime = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat(datePattern);
        String dateString = formatter.format(currentTime);
        Date d = null;
        try {
            d = formatter.parse(dateString);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return d;
    }

    /**
     * 当前时间转换成特定形式Date
     *
     * @param datePattern
     *
     * @return
     */
    public static String getNowDateStrByPattern(String datePattern) {
        Date currentTime = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat(datePattern);
        String dateString = formatter.format(currentTime);
        return dateString;
    }

    /**
     * 获取各个时区的时间，默认格式化为：yyyy-MM-dd HH:mm:ss
     * 
     * @param timeZoneOffset
     * @return
     */
    public static String getFormatedDateString(float timeZoneOffset) {
        if (timeZoneOffset > 13 || timeZoneOffset < -12) {
            timeZoneOffset = 0;
        }
        int newTime = (int) (timeZoneOffset * 60 * 60 * 1000);
        TimeZone timeZone;
        String[] ids = TimeZone.getAvailableIDs(newTime);
        if (ids.length == 0) {
            timeZone = TimeZone.getDefault();
        } else {
            timeZone = new SimpleTimeZone(newTime, ids[0]);
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.setTimeZone(timeZone);
        return sdf.format(new Date());
    }

    /**
     * 获取当前年
     *
     * @return
     */
    public static Integer getCurrentYear() {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.YEAR);
    }

    /**
     * 得到下一个日期
     *
     * @param date
     * @param step
     *
     * @return
     */
    public static Date getNextDate(Date date, int step) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.DATE, step);
        return c.getTime();
    }

    public static String getNextDate(String batchNo, String pattern, int step) {
        Date date = getDateByGiven(batchNo, pattern);
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.DATE, step);
        return getStringByPattern(c.getTime(), pattern);
    }

    /**
     * 根据日期和格式得到Date形式日期
     *
     * @param date
     * @param pattern
     *
     * @return
     */
    public static Date getDateByPattern(Date date, String pattern) {
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        String dateString = formatter.format(date);
        Date d = null;
        try {
            d = formatter.parse(dateString);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return d;
    }

    /**
     * 根据日期和格式得到String形式日期
     *
     * @param date
     * @param pattern
     *
     * @return
     */
    public static String getStringByPattern(Date date, String pattern) {
        Date currentTime = date;
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        String dateString = formatter.format(currentTime);
        return dateString;
    }

    /**
     * 根据给定的字符串日期，和形式，转化成Date
     *
     * @param date
     * @param pattern
     *
     * @return
     */
    public static Date getDateByGiven(String date, String pattern) {
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        Date d = null;
        try {
            d = formatter.parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return d;
    }

    /**
     * 计算两个日期的时间间隔
     *
     * @param startday
     * @param endday
     *
     * @return
     */
    public static int getIntervalDays(Date startday, Date endday) {
        if (startday.after(endday)) {
            Date cal = startday;
            startday = endday;
            endday = cal;
        }
        long sl = startday.getTime();
        long el = endday.getTime();
        long ei = el - sl;
        return (int) (ei / (1000 * 60 * 60 * 24));
    }

    /**
     * 计算两个日期的时间间隔
     * 
     * @param startday
     * @param endday
     * @return 两个日期之间的间隔秒数
     */
    public static long getIntervalSeconds(Date startday, Date endday) {
        if (startday.after(endday)) {
            Date cal = startday;
            startday = endday;
            endday = cal;
        }
        long sl = startday.getTime();
        long el = endday.getTime();
        long ei = el - sl;
        return (long) (ei / 1000);
    }

    /**
     * @param date
     * @param month
     *
     * @return
     */
    public static Date getNextDateByMonth(Date date, int month) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.MONTH, month);
        return c.getTime();
    }

    /**
     * 过去多少秒数
     * 
     * @param date
     * @param seconds
     * @return
     */
    public static Date getNextDateBySeconds(Date date, int seconds) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.SECOND, seconds);
        return c.getTime();
    }

    /**
     * 根据给出的日期获取本年的第一天的日期
     *
     * @param date
     *
     * @return
     */
    public static Date getBeginOfYear(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.set(Calendar.MONTH, 0);
        c.set(Calendar.DATE, 31);
        return c.getTime();
    }

    /**
     * 根据给出的日期获取当天的0点时间
     * @param date
     * @return
     */
    public static Date getBeginOfDay(Date... date){
        Calendar instance = Calendar.getInstance();
        if(date != null && date.length > 0){
            instance.setTime(date[0]);
        }
        instance.set(Calendar.HOUR_OF_DAY,0);
        instance.set(Calendar.MINUTE,0);
        instance.set(Calendar.SECOND,0);
        return instance.getTime();
    }
    /**
     * 根据给出的日期获取本年的最后一天的日期
     *
     * @param date
     *
     * @return
     */
    public static Date getEndOfYear(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.set(Calendar.MONTH, 11);
        c.set(Calendar.DATE, 31);
        return c.getTime();
    }

    /**
     * 获取上个月的第一天日期
     *
     * @param date
     *
     * @return
     */
    public static Date getLastDateBegin(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.MONTH, -1);
        c.set(Calendar.DATE, 1);
        return c.getTime();
    }

    /**
     * 获取上个月的最后一天日期
     *
     * @param date
     *
     * @return
     */
    public static Date getLastDateEnd(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.set(Calendar.DATE, 1);
        c.add(Calendar.DATE, -1);
        return c.getTime();
    }

    /**
     * 用指定日期减去一个天数，得到相减后的日期
     *
     * @param resourceDate
     * @param day
     *
     * @return
     */
    public static Date minusDate(Date resourceDate, int day) {
        try {
            SimpleDateFormat dft = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date beginDate = new Date();
            Calendar date = Calendar.getInstance();
            date.setTime(beginDate);
            date.set(Calendar.DATE, date.get(Calendar.DATE) - day);
            Date endDate = dft.parse(dft.format(date.getTime()));
            return endDate;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    /**
     * 用指定日期减去一个天数，得到相减后的日期"yyyy-MM-dd HH:mm:ss"
     *
     * @param resourceDate
     * @param day
     *
     * @return
     */
    public static String minusTime(Date resourceDate, int day) {
        try {
            SimpleDateFormat dft = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date beginDate = new Date();
            Calendar date = Calendar.getInstance();
            date.setTime(beginDate);
            date.set(Calendar.DATE, date.get(Calendar.DATE) - day);
            String endDate = dft.format(date.getTime());
            return endDate;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 将毫秒转成日期
     *
     * @param ackBegin
     *
     * @return
     */
    public static Date transferToDate(Long ackBegin) {
        if (ackBegin == null) {
            return null;
        }
        Date date = DateUtil.getDateByPattern(new Date(ackBegin), "yyyy-MM-dd HH:mm:ss");
        return date;
    }

    /**
     * 比较给定日期是否在指定日期区间
     *
     * @param date
     * @param releaseDateStr
     * @param backCaseDateStr
     *
     * @return
     */
    public static boolean compareDateStr(Date date, String releaseDateStr, String backCaseDateStr, String pattern) {
        boolean flag = false;
        if (date != null && !StringUtils.isEmpty(releaseDateStr) && !StringUtils.isEmpty(backCaseDateStr)) {
            Date curDate = DateUtil.getDateByPattern(date, pattern);
            Date beginDate = DateUtil.getDateByGiven(releaseDateStr, pattern);
            Date endDate = DateUtil.getDateByGiven(backCaseDateStr, pattern);
            if (curDate.getTime() >= beginDate.getTime() && curDate.getTime() <= endDate.getTime()) {
                flag = true;
            }
        }
        return flag;
    }

    /**
     * 获取所在日期区间
     *
     * @param d
     *
     * @return
     */
    public static List<String> getRangeDate(Date d, int beginNum, int endNum, String format) {
        List<String> list = new ArrayList<String>();
        Date curDate = d; // 日期参数
        int curDay = curDate.getDate(); // 当前日期几号
        if (curDay >= beginNum) {
            // 向下个月取值
            // 得到本月num号日期
            String curDateStr = DateUtil.getStringByPattern(curDate, "yyyy-MM-dd");
            curDateStr = curDateStr.substring(0, curDateStr.length() - 2) + beginNum;
            Date date = DateUtil.getDateByGiven(curDateStr, "yyyy-MM-dd");
            while (true) {
                list.add(DateUtil.getStringByPattern(date, format));
                if (date.getDate() == endNum) {
                    // 最后一个
                    break;
                } else {
                    date = DateUtil.getNextDate(date, 1);
                }
            }
        } else {
            // 向上个月取值
            Date lastDate = DateUtil.getNextDateByMonth(curDate, -1);
            String lastDateStr = DateUtil.getStringByPattern(lastDate, "yyyy-MM-dd");
            lastDateStr = lastDateStr.substring(0, lastDateStr.length() - 2) + beginNum;
            Date date = DateUtil.getDateByGiven(lastDateStr, "yyyy-MM-dd");
            while (true) {
                list.add(DateUtil.getStringByPattern(date, format));
                if (date.getDate() == endNum) {
                    // 最后一个
                    break;
                } else {
                    date = DateUtil.getNextDate(date, 1);
                }
            }
        }
        return list;
    }

    /**
     * 获取list中两端值
     *
     * @return
     */
    public static List<String> getBothEnds(List<String> list) {
        List<String> result = new ArrayList<String>();
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                if (i == 0 || i == list.size() - 1) {
                    result.add(list.get(i));
                }
            }
        }
        return result;
    }

    /**
     * 获取当前的UNIX时间戳
     * 
     * @return
     */
    public static int getUnixTimeStamp() {
        long rest = System.currentTimeMillis() / 1000L;
        return (int) rest;
    }

    /**
     * 将UNIX时间戳转为指定的时间格式
     * 
     * @param timestampString
     * @param formats
     * @return
     */
    public static Date UNIXTimeStamp2Date(String timestampString, String formats) {
        try {
            String dateStr = new SimpleDateFormat(formats).format(new Date(Long.valueOf(timestampString) * 1000));
            return new SimpleDateFormat(formats).parse(dateStr);
        } catch (ParseException e) {
            e.printStackTrace();
            return new Date();
        }
    }

    public static String timeStamp2Date(String timestampString, String formats) {
        DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        long now = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(now);
        return formatter.format(calendar.getTime());
    }

    /**
     * <ol>
     * 2018年1月16日18:23:16 <br>
     * 获取两个时间相差的毫秒数值
     * </ol>
     * 
     * @author 郑明亮
     * @param startday 开始日期
     * @param endday 结束日期
     * @return
     */
    public static long getTimeGapsInMilliseconds(Date startday, Date endday) {
        if (startday.after(endday)) {
            Date cal = startday;
            startday = endday;
            endday = cal;
        }
        long sl = startday.getTime();
        long el = endday.getTime();
        long ei = el - sl;
        return ei;
    }

    /**
     * 获取前一天日期
     */
    public static String getLastDay() {

        SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = new Date();

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, -1);
        date = calendar.getTime();
        String lastDate = sf.format(date);
        return lastDate;
    }

    /**
     * 获取date当天的剩余秒数
     * 
     * @param date
     * @return
     */
    public static long getLeftSeconds(Date date) {
        Date nextDate = DateUtil.getNextDate(date, 1);
        String nextDateStr = DateUtil.getStringByPattern(nextDate, "yyyy-MM-dd");
        nextDateStr += " 00:00:00";
        Date nextDateBegin = DateUtil.getDateByGiven(nextDateStr, "yyyy-MM-dd HH:mm:ss");
        return DateUtil.getIntervalSeconds(date, nextDateBegin);
    }

    /**
     * 获取前i小时的时间
     * @param i
     * @return
     */
    public static String getLastHour(int i){
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(Calendar.HOUR,
                calendar.get(Calendar.HOUR) - i);// 让日期加1

        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(calendar.getTime());
    }
    /**
     * 时间转换
     * @param timestamp 格式：2018-07-07T07:36:23.000
     * @return
     */
    public static String getUtcTimeByStamp(String timestamp) {
        String time = timestamp + " UTC";
        Date date = getDateByGiven(time, "yyyy-MM-dd'T'HH:mm:ss.SSS Z");
        return DateUtil.getStringByPattern(date, "yyyy-MM-dd HH:mm:ss");
    }

    public static int getDaysOfMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
    }
    
    public static void main(String[] args) {
        long Sy = System.currentTimeMillis();
        // Date d = getDateByGiven("2017-11-17 00:55:11", "yyyy-MM-dd HH:mm:ss");
        // Date date = getNextDateBySeconds(d, -3600);
        // System.out.println(getStringByPattern(date, "yyyy-MM-dd HH:mm:ss"));
        // System.out.println(UNIXTimeStamp2Date("1511525395", "yyyy-MM-dd HH:mm:ss"));
        // System.err.println(getLeftSeconds(new Date()));
        //System.out.println(getFormatedDateString(0));
        //System.out.println(getUtcTimeByStamp("2018-07-11T03:12:47.000"));
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(Calendar.HOUR,
                calendar.get(Calendar.HOUR) - 1);// 让日期加1
        System.out.println(calendar.get(Calendar.DATE));// 加1之后的日期Top
        System.out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SS").format(calendar.getTime()));
        
        Date start = DateUtil.getDateByGiven("2020-11-01", "yyyy-MM-dd HH");
        Date end = DateUtil.getDateByGiven("2020-11-30", "yyyy-MM-dd HH");
        System.out.println(getIntervalDays(start, end));
        
    }

}