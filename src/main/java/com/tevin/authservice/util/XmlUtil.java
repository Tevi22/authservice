package com.tevin.authservice.util;

import com.tevin.authservice.model.Users;
import jakarta.xml.bind.*;

import java.io.File;

/**
 * Utility class for reading and writing XML user data.
 */
public class XmlUtil {

    private static final String FILE_PATH = "src/main/resources/users.xml";

    /**
     * Reads users from the XML file.
     */
    public static Users readUsers() throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(Users.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        return (Users) unmarshaller.unmarshal(new File(FILE_PATH));
    }

    /**
     * Writes updated user list back to XML file.
     */
    public static void writeUsers(Users users) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(Users.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.marshal(users, new File(FILE_PATH));
    }
}
