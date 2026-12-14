public class post {
    private int postid;
    private String authorname;
    private  String caption;
    private int postLikes;

    public post(int postid,String authorname,String caption,int postLikes){
        this.postid=postid;
        this.authorname=authorname;
        this.caption=caption;
        this.postLikes=postLikes;
    }

    public int getPostid() {
        return postid;
    }

    public String getAuthorname() {
        return authorname;
    }

    public String getCaption() {
        return caption;
    }

    public int getPostLikes() {
        return postLikes;
    }
    public void likepost(){
        postLikes++;
    }
    public void display(){
        System.out.println("Post ID: " + getPostid() + " | Author: @" + getAuthorname());
        System.out.println("Caption: " + getCaption());
        System.out.println("Likes: " + getPostLikes());
        System.out.println("------------------------------------");
    }
}
