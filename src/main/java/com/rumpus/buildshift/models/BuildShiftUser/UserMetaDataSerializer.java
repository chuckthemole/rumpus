package com.rumpus.buildshift.models.BuildShiftUser;

import java.io.IOException;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

import com.rumpus.common.Builder.LogBuilder;
import com.rumpus.common.Log.CommonLogging;
import com.rumpus.common.Log.ICommonLogger;
import com.rumpus.common.Model.AbstractMetaDataSerializer;
import com.rumpus.common.User.AbstractCommonUserMetaData;

public class UserMetaDataSerializer extends AbstractMetaDataSerializer<UserMetaData> {

    private static final ICommonLogger LOGGER = CommonLogging
            .createLogger(UserMetaDataSerializer.class);

    public UserMetaDataSerializer() {
        super(SerializationType.JSON);
    }

    @Override
    public void writeJson(JsonWriter out, UserMetaData object) throws IOException {
        final String log = LogBuilder
                .logBuilderFromStringArgs(UserMetaData.class,
                        "UserMetaData::createTypeAdapter()::write()")
                .toString();
        LOGGER.infoLevel(log);
        out.beginObject();
        out.name(AbstractCommonUserMetaData.USER_CREATION_DATE_TIME);
        out.value(object.getStandardFormattedCreationTime());
        out.name(AbstractCommonUserMetaData.USER_PHOTO_LINK);
        out.value(object.getPhotoLink());
        out.name(AbstractCommonUserMetaData.USER_ABOUT_ME);
        out.value(object.getAboutMe());
        out.endObject();
    }

    @Override
    public UserMetaData readJson(JsonReader in) throws IOException {
        final String log = LogBuilder
                .logBuilderFromStringArgs(UserMetaData.class,
                        "UserMetaData::createTypeAdapter()::read()")
                .toString();
        LOGGER.infoLevel(log);
        UserFactory userFactory = new UserFactory();
        UserMetaData userMetaData = userFactory.createMetaData();
        in.beginObject();
        String fieldname = null;

        while (in.hasNext()) {
            JsonToken token = in.peek();

            if (token.equals(JsonToken.NAME)) {
                // get the current token
                fieldname = in.nextName();
            }

            if (AbstractCommonUserMetaData.USER_CREATION_DATE_TIME.equals(fieldname)) {
                // move to next token
                token = in.peek();
                userMetaData.setCreationTime(in.nextString());
            }

            if (AbstractCommonUserMetaData.USER_PHOTO_LINK.equals(fieldname)) {
                // move to next token
                token = in.peek();
                userMetaData.setPhotoLink(in.nextString());
            }

            if (AbstractCommonUserMetaData.USER_ABOUT_ME.equals(fieldname)) {
                // move to next token
                token = in.peek();
                userMetaData.setAboutMe(in.nextString());
            }
        }
        in.endObject();
        return userMetaData;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toString'");
    }
}
