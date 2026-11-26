package com.college.controllers;


import com.college.Post;
import com.college.User;
import com.college.responses.BasicResponse;
import com.college.responses.ServerTimeResponse;
import com.college.responses.UserDataResponse;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.List;
import java.util.Random;


@RestController
public class GeneralController {
    private User user;

    @PostConstruct
    public void init () {
        this.user = new User();
        user.setFirstName("Shai");
        user.setLastName("Givati");
        Post post = new Post();
        post.setText("Check out my new computer");
        post.setTime(new Date());
        user.setPostList(List.of(post));
    }

    @RequestMapping ("server-time")
    public BasicResponse getServerTime () {
        Date date = new Date();
        ServerTimeResponse serverTimeResponse = new ServerTimeResponse(
                true,
                null,
                date.toString()
        );
        return serverTimeResponse;
    }

    @RequestMapping(value = "random")
    public int getRandomNumber (int start, int end) {
        Random random = new Random();
        return random.nextInt(start, end);
    }

    @RequestMapping ("data")
    public UserDataResponse getUserData () {
        return new UserDataResponse(true, null, this.user);
    }

}
