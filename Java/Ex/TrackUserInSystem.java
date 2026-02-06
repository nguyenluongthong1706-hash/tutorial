import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
public class TrackUserInSystem{
    public static void main(String[] args){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        User user1 = new User("bob",LocalDateTime.parse("12/06/2024 01:00",f));
        User user2 = new User("alice",LocalDateTime.parse("13/06/2024 01:00",f));
        User user3 = new User("json",LocalDateTime.parse("14/06/2024 01:00",f));
        User user4 = new User("bill",LocalDateTime.parse("15/06/2024 01:00",f));
        User user5 = new User("bob",LocalDateTime.parse("12/06/2024 01:00",f));
        User user6 = new User("bob",LocalDateTime.parse("18/06/2024 01:00",f));
        User user7 = new User("bill",LocalDateTime.parse("15/06/2024 01:00",f));
        User user8 = new User("bob",LocalDateTime.parse("12/06/2024 01:00",f));
        User user9 = new User("bob",LocalDateTime.parse("15/06/2024 01:00",f));
        ArrayList<User> users = new ArrayList<>();
        users.add(user1);
        users.add(user2);
        users.add(user3);
        users.add(user4);
        users.add(user5);
        users.add(user6);
        users.add(user7);
        users.add(user8);
        users.add(user9);
        String s = findMostActiveUserOfDayV1(users);
        System.out.println(s);
    }
    // Find the user who accessed the system most in a day
    public static String findMostActiveUserOfDayV1(ArrayList<User> users){
        ArrayList<User> activeUserOfDayList = new ArrayList<User>();
        parent: for(int i=0; i< users.size();i++){
            for(int j=0;j<activeUserOfDayList.size();j++){
                if(
                    activeUserOfDayList.get(j).getUser().equals(users.get(i).getUser())
                    ||
                    activeUserOfDayList.get(j).getDateOfTimeStamp().equals(users.get(i).getDateOfTimeStamp())
                ){
                    activeUserOfDayList.get(j).addCount();
                    continue parent;
                }
            }
            users.get(i).addCount();
            activeUserOfDayList.add(users.get(i));
        }
        int currentUser = -1;
        if (activeUserOfDayList.size()>0){
            for(int i =0; i<activeUserOfDayList.size();i++){
                if(currentUser<0){
                    currentUser=i;
                    continue;
                }
                if(activeUserOfDayList.get(i).getCount()>activeUserOfDayList.get(currentUser).getCount()){
                    currentUser=i;
                }
            }
        }
        if(currentUser>=0){
            return activeUserOfDayList.get(currentUser).getUser();
        }else{
            return "User is unavailable!";
        }
    }
}

class User{
    String userId;
    int count = 0;
    // DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/YYYY");
    LocalDateTime timeStamp;

    public  User (String userId, LocalDateTime timeStamp ){
        this.userId = userId;
        this.timeStamp = timeStamp;
    }

    public String getUserId(){
        return this.userId;
    }

    public LocalDateTime getTimeStamp(){
        return this.timeStamp;
    }

    public LocalDate getDateOfTimeStamp(){
        return this.timeStamp.toLocalDate();
    }

    public int getCount(){
        return this.count;
    }

    public void addCount(){
        this.count++;
    }

    public String getUser(){
        return "{ user_id: "+this.userId+ ", count: "+this.count+", timeStamp: "+this.timeStamp.toLocalDate()+"}";
    }
}