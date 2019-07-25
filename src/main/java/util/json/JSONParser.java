package util.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import entities.PersonDetails;
import entities.PostDetails;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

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
     * @param index
     * @return
     * @throws IOException
     */
    public PersonDetails getPersonDetails(int index) throws IOException
    {
        byte[] jsonData = Files.readAllBytes(Paths.get(JSONConstants.USER_PATH));
        ObjectMapper objectMapper = new ObjectMapper();
        List<PersonDetails> personDetailsList =
                objectMapper.readValue(jsonData, new TypeReference<List<PersonDetails>>() {});
        return personDetailsList.get(index) ;
    }

    /**
     * Get post's details
     * @param index
     * @return
     * @throws IOException
     */
    public PostDetails getPostDetails(int index) throws IOException
    {
        byte[] jsonData = Files.readAllBytes(Paths.get(JSONConstants.POST_PATH));
        ObjectMapper objectMapper = new ObjectMapper();
        List<PostDetails> postDetailsList =
                objectMapper.readValue(jsonData, new TypeReference<List<PostDetails>>() {});
        return postDetailsList.get(index);
    }
}
