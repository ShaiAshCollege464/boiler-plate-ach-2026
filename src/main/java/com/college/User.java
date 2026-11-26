package com.college;

import java.util.List;

public class User {
    private String firstName;
    private String lastName;
    private List<Post> postList;

    public User() {
    }


    public User(String firstName, String lastName, List<Post> postList) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.postList = postList;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<Post> getPostList() {
        return postList;
    }

    public void setPostList(List<Post> postList) {
        this.postList = postList;
    }
}
