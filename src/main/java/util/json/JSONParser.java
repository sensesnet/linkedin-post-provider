package util.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import entities.PersonDetails;
import entities.PostDetails;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * @author sensesnet <br />
 * Copyright 2019 Eshted LLC. All rights reserved.
 * <p>
 * JSON file parser on Jackson lib.
 */
public class JSONParser
{
    /**
     * Get person's details
     *
     * @param personType
     * @return
     * @throws IOException
     */
    public PersonDetails getPersonDetails(String personType) throws IOException
    {
        byte[] jsonData = Files.readAllBytes(Paths.get(JSONConstants.USER_PATH));
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonData, PersonDetails.class);
    }

    /**
     * Get post's details
     * @param postType
     * @return
     * @throws IOException
     */
    public PostDetails getPostDetails(String postType) throws IOException
    {
        byte[] jsonData = Files.readAllBytes(Paths.get(JSONConstants.POST_PATH));
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonData, PostDetails.class);
    }
}
