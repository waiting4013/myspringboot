package com.crazy.myspringboot;

import com.crazy.myspringboot.entity.User;
import org.javers.core.Javers;
import org.javers.core.JaversBuilder;
import org.javers.core.diff.Diff;

public class test1 {


    public static void main(String[] args) {
        Javers javers = JaversBuilder.javers().build();
        User user1 = new User();
        user1.setSex("1");
        user1.setAge(12);
        user1.setUserName("张三");

        User user2 = new User();
        user2.setSex("1");
        user2.setAge(13);
        user2.setUserName("李四");
        Diff diff = javers.compare(user1, user2);
        String s = diff.prettyPrint();
        System.out.println(s);
    }
}
