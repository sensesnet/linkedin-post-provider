package entities;

/**
 * @author sensesnet <br />
 * Copyright 2019 Eshted LLC. All rights reserved.
 * <p>
 * Post details for creating new post
 */
public class PostDetails
{
    private String postText;
    private String postPhoto;
    private String postTags;

    public String getPostText()
    {
        return postText;
    }

    public void setPostText(String postText)
    {
        this.postText = postText;
    }

    public String getPostPhoto()
    {
        return postPhoto;
    }

    public void setPostPhoto(String postPhoto)
    {
        this.postPhoto = postPhoto;
    }

    public String getPostTags()
    {
        return postTags;
    }

    public void setPostTags(String postTags)
    {
        this.postTags = postTags;
    }

    @Override
    public String toString()
    {
        return "PostDetails{" +
                "postText='" + postText + '\'' +
                ", postPhoto='" + postPhoto + '\'' +
                ", postTags='" + postTags + '\'' +
                '}';
    }
}
