package model;
import java.util.*;
 
public class Sprint {
    String id;
    List<Story> stories;
 
    public Sprint(String id) {
        this.id = id;
        this.stories = new ArrayList<>();
    }
 
    public void addStory(Story story) {
            if(story == null) return ;
        stories.add(story);
    }
 
    public void removeStory(Story story) {
        if(story == null) return ;
        stories.remove(story);
    }
 
    public void printStories() {
        for (Story s : stories) {
            System.out.println(s.id + " - " + s.title);
        }
    }
}