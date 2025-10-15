package org.example.codilityTest;
import java.util.HashMap;
import java.util.Map;
public class SecondTask {
    public static class UrlBuilder {

    /*
Builder is one of the most widely used Creation Design Patterns.
It abstracts the initialization of a complex object and provides a fluent API for creating an instance.

Here is an example of a URL address with its parts:
http://www.codility.com:8080/test/hello/world?key1=value1&key2=value2
|    |       |       |    |    |    |    |    |    |    |    |    |    |
schema host   port    path query params

Your task

Your task is to develop a UrlBuilder class to create a URL in a more fluent way:

Your class should have the following methods:

- schema(String s) – to change schema from http to https
- host(String s) – to set host
- port(int p) – to set port
- path(String s) – to set path
- queryParam(Map<String, String>) – to set query parameters (see Example)
- build() – returns a URL like the previously cited example

Assumptions
- Assume path() method always includes / at the beginning of the string
- Assume the given parameters do not need to be encoded
The order of query parameters does not matter. Given queryParam(Map<String, String> { "key1", "value1", "key2", "value2" })
both key1=value1&key2=value2 and key2=value2&key1=value1 are valid

Examples
Below is the list of example UrlBuilder executions and their expected results:

new UrlBuilder()
  .host("codility.com")
  .build()
// http://codility.com

new UrlBuilder()
  .host("codility.com")
  .port(8080)
  .build()
// http://codility.com:8080

new UrlBuilder()
  .host("codility.com")
  .port(8080)
  .path("/test/hello/world")
  .queryParam(Map.ofEntries(Map.entry("key1", "value1"), Map.entry("key2", "value2")))
  .build()
// http://codility.com:8080/test/hello/world?key1=value1&key2=value2


     */

    /*
UrlBuilder is a separate class (can be inner or top-level).

It stores parts of a URL: scheme, host, port, path, and queryParams.

Each method (host(), port(), path(), etc.) sets a value and returns this for chaining.

Default scheme is "http", but https() method changes it.

queryParams() adds multiple query parameters using a map.

build() joins all parts into a complete URL string.

If port == -1, port is skipped in the result.

If there are no query parameters, the ? part is skipped.

 URL:

şema (example http veya https)

host (example www.codility.com)

port (example 8080)

path (example /test/hello/world)

query param (example key1=value1&key2=value2)
     */





        private String scheme = "http";//It is the beginning part of the URL.I started with "http" by default. I will change it later, so  we can use .schema("https").
        private String host = "";//This is the website name. Why is it empty? Because the user will set it using .host("codility.com").
        private int port = -1; //This is the port number. It means "no port yet". If user adds a port, we show it in the final URL.
        private String path = "";//This is the path in the URL after the domain. /test/hello/world==> Because path is optional. If the user sets it with .path(...), we add it.
        private Map<String, String> queryParams = new HashMap<>();//These are the query parameters at the end of the URL.
        //Why empty Map? Because the user can add key-value pairs using .queryParam(...).


        public UrlBuilder https() {//Sets the scheme (protocol) of the URL to https.
            scheme = "https";//By default, it was http. If we want a secure connection, we call this method. now https
            return this;// It returns the current object so we can keep building.
        }

        public UrlBuilder host(String h) {//Sets the host part of the URL (like www.example.com).
            host = h;//h is the host name you pass. means: assign the host field to the value h.
            return this;
        }

        public UrlBuilder port(int p) {//Sets the port number (like 8080).Some websites use custom ports.
            port = p;  //saves the port into the object.
            return this;
        }

        public UrlBuilder path(String p) {//Sets the path inside the website. Example: /hello/world
            path = p; //saves the path string into the object.
            return this;
        }

        public UrlBuilder queryParams(Map<String, String> params) {//A Map of key-value pairs is given (like {"key1":"value1"}).
            //It adds query parameters to the URL.The part after ? in a URL.
            //like:http://site.com?key1=value1&key2=value2
            queryParams.putAll(params);//Adds all these new parameters into the current queryParams map.
            return this;//Returns the same object so you can chain .queryParams(...).build() easily.
        }

        public String build() { //It builds the full URL string from the parts: scheme, host, port, and path.
            StringBuilder url = new StringBuilder(); //Create a new text builder for combining parts.
            url.append(scheme).append("://").append(host); //Adds the start of the URL (like http://codility.com).

            if (port != -1) {//If port is not set, nothing is added. It only works if port is set, because of the check:
                url.append(":").append(port);//If a port is set, add it (like :8080), otherwise skip
            }

            url.append(path);//Add the path (like /test/hello).

            if (!queryParams.isEmpty()) {//Checks if there are any query parameters.
                url.append("?");//Adds ? to start the query section in the URL
                for (Map.Entry<String, String> entry : queryParams.entrySet()) {//Adds each query pair in this format: key=value&
                    url.append(entry.getKey()).append("=").append(entry.getValue()).append("&");//This line builds part of the URL’s query string.
                    //entry.getKey() gets the query parameter’s key (like "key1").It adds an equals sign =.
                    //entry.getValue() gets the value for that key (like "value1").Then it adds an ampersand & to separate this query parameter from the next one.https and
                }
                url.deleteCharAt(url.length() - 1);//Removes the extra & at the end.
            }

            return url.toString();//Returns the final full URL as a string.
        }


    }
}


