package practice2;

public class Time {

    private int hour;
    private int minute;
    private int second;

    public Time(int h, int m, int s) {
        this.hour = h;
        this.minute = m;
        this.second = s;
    }

    public String toUniversal() {
        StringBuilder sb = new StringBuilder();

        if (hour < 10) sb.append("0").append(hour).append(":");
        else sb.append(hour).append(":");

        if (minute < 10) sb.append("0").append(minute).append(":");
        else sb.append(minute).append(":");

        if (second < 10) sb.append("0").append(second);
        else sb.append(second);

        return sb.toString();
    }

    public String toStandard() {
        int h = hour;             
        boolean pm = false;

        if (h >= 12) pm = true;    

        if (h == 0) h = 12;        //  12 AM
        else if (h > 12) h -= 12;  // 11 PM

        StringBuilder sb = new StringBuilder();

        if (h < 10) sb.append("0").append(h).append(":");
        else sb.append(h).append(":");

        if (minute < 10) sb.append("0").append(minute).append(":");
        else sb.append(minute).append(":");

        if (second < 10) sb.append("0").append(second);
        else sb.append(second);

        sb.append(pm ? " PM" : " AM");

        return sb.toString();
    }

    public Time add(Time t1, Time t2) {
        int newHour = t1.hour + t2.hour;
        int newMinute = t1.minute + t2.minute;
        int newSecond = t1.second + t2.second;

        if (newSecond >= 60) {
            newSecond -= 60;
            newMinute++;
        }

        if (newMinute >= 60) {
            newMinute -= 60;
            newHour++;
        }

        if (newHour >= 24) {
            newHour -= 24;
        }

        return new Time(newHour, newMinute, newSecond);
    }

    
}
