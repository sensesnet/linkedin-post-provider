package util.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.type.TypeFactory;
import entities.PersonDetails;
import entities.PostDetails;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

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
        Map<Integer, PersonDetails> map = new ObjectMapper().readValue(jsonData,
                TypeFactory.defaultInstance()
                        .constructMapType(Map.class, Integer.class, PersonDetails.class));
        return map.get(index);
    }

    /**
     * Get post's details
     *
     * @param index
     * @return
     * @throws IOException
     */
    public PostDetails getPostDetails(int index) throws IOException
    {
        byte[] jsonData = Files.readAllBytes(Paths.get(JSONConstants.POST_PATH));
        Map<Integer, PostDetails> map = new ObjectMapper().readValue(jsonData,
                TypeFactory.defaultInstance()
                        .constructMapType(Map.class, Integer.class, PostDetails.class));
        return map.get(index);
    }
}
