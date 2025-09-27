package com.happy.newjava;

public class SwitchNewTest {
    public static void main(String[] args) {
        String dayOfWeek = "MON";
        switch (dayOfWeek) {
            case "MON":
            case "TUE":
            case "WED":
            case "THU":
            case "FRI":
                System.out.println("工作日");
                break;
            case "SAT":
            case "SUN":
                System.out.println("休息日");
                break;
            default:
                System.out.println("无效的星期");
        }
        // 下面是新的写法：
        String dayType = switch (dayOfWeek) {
            case "MON", "TUE", "WED", "THU", "FRI" -> "工作日";
            case "SAT", "SUN" -> "休息日";
            default -> "无效的星期";
        };
        System.out.println(dayType);
    }
}
