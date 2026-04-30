class MyBirthday{
    int year;
    int month;
    int day;

    public MyBirthday(int a, int b, int c){
        year = a;
        month = b;
        day = c;
    }

    public String toWareki(){
        String gengou = "";
        int nenn = 0;
        if(year >= 2019){
            if(year == 2019 && month <= 4){
                gengou = "平成";
                nenn = year - 1989 + 1;
            }
            gengou = "令和";
            nenn = year - 2019 + 1;
        }else if(year >= 1989){
            if(year == 1989 && (month == 1 && day <= 7)){
                gengou = "昭和";
                nenn = year - 1926 + 1;
            }
            gengou = "平成";
            nenn = year - 1989 + 1;
        }else if(year >= 1926){
            if(year == 1926 && (month <= 12 && day < 25)){
                gengou = "大正";
                nenn = year - 1912 + 1;
            }
            gengou = "昭和";
            nenn = year - 1926 + 1;
        }else if(year >= 1912){
            if(year == 1912 && (month <= 7 && day < 30)){
                gengou = "明治";
                nenn = year - 1868 + 1; 
            }
            gengou = "大正";
            nenn = year - 1912 + 1;
        }else if(year >= 1868){
            gengou = "明治";
            nenn = year - 1868 + 1;
        }
        return gengou + nenn;
    }

    public String getDayOfWeek(){
        if(month <= 2){
            month = month + 12;
            year = year - 1;
        }
        int Y = year % 100;
        int C = year / 100;
        int youbi = (5 * C + Y + (Y / 4) + (C /4) + (26 * (month + 1) / 10) + day) % 7;
        if(youbi == 0){
            return "土";
        }else if(youbi == 1){
            return "日";
        }else if(youbi == 2){
            return "月";
        }else if(youbi == 3){
            return "火";
        }else if(youbi == 4){
            return "水";
        }else if(youbi == 5){
            return "木";
        }
        return "金";
    }

    public String toString(){
        return new String(year + "(" + toWareki() + ")年" + month + "月" + day + "日(" + getDayOfWeek() + ")");
    }
}