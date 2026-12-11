package core;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpecFactory {
    public static ResponseSpecification baseResponseSpecSuccess(){
        return new ResponseSpecBuilder()
                .log(LogDetail.BODY)
                .build();
    }
}
