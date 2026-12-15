package adapter.useradapter;

import builder.User;

public class ResponseFromApi {
    public String getUser() {

        return """
               <User>
                   <Id>101</Id>
                   <Name>Adarsh</Name>
               </User>
               """;
    }
}
