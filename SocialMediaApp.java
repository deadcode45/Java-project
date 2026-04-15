import java.util.ArrayList;


class Post {
    private String content;
    private int likeCount;
    private ArrayList<String> comments;

    // Constructor
    public Post(String content) {
        this.content = content;
        this.likeCount = 0;
        this.comments = new ArrayList<>();
    }

    // Increment likes
    public void incrementLike() {
        likeCount++;
    }

    // Add comment
    public void addComment(String comment) {
        comments.add(comment);
    }

    // Display post
    public void displayPost() {
        System.out.println("Post: " + content);
        System.out.println("Likes: " + likeCount);
        System.out.println("Comments:");

        for (String comment : comments) {
            System.out.println("• " + comment);
        }
        System.out.println();
    }
}

// User Class
class User {
    private String userName;

    // Constructor
    public User(String userName) {
        this.userName = userName;
    }

    // Like post
    public void likePost(Post post) {
        post.incrementLike();
    }

    // Comment on post
    public void commentOnPost(Post post, String comment) {
        post.addComment(userName + ": " + comment);
    }
}


public class SocialMediaApp {
    public static void main(String[] args) {

        // Create users
        User user1 = new User("Aman");
        User user2 = new User("Riya");

        // Create posts
        Post post1 = new Post("Hello World");
        Post post2 = new Post("Learning Java");

        // Interactions
        user1.likePost(post1);
        user2.likePost(post1);

        user1.commentOnPost(post1, "Nice post");
        user2.commentOnPost(post1, "Welcome");

        user1.likePost(post2);
        user2.likePost(post2);
        user2.likePost(post2);

        user1.commentOnPost(post2, "Great");
        user2.commentOnPost(post2, "Helpful content");

        // Display feed
        System.out.println("===== Social Media Feed =====\n");
        post1.displayPost();
        post2.displayPost();
    }
}