package taskmanager;


import java.util.LinkedList;
import java.util.List;

public class TaskManager {
    public static void main(String[] args) {


        List<String> tasks = new LinkedList<>();
        tasks.add("Login");
        tasks.add("Upload Files");
        tasks.add("Download Files");
        tasks.add("Logout");
        System.out.println(" Firts Tasks: " + tasks);
         int middlesize = tasks.size()/2;
         tasks.add(middlesize,"CheckNotifications");

        System.out.println(tasks.remove(0));
        System.out.println(tasks);
        System.out.println(tasks.remove(tasks.size() - 1));
        System.out.println(tasks);

    }
}
