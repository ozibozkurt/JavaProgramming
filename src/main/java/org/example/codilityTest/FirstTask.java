package org.example.codilityTest;

import java.util.Map;
import java.util.HashMap;


public class FirstTask {
    /*
 The system you work with on a daily basis runs multiple microservices. You have been asked to prepare
 an aggregation that represents the number of user visits to all microservices, for use by data analysts.
The architect you're working with has already designed the API, which consists of a single class: VisitCounter.
VisitCounter has a single method, count.
It returns Map<Long, Long> - this map should contain the number of visits by the user with a given ID.

This method accepts an array of Map<String, UserStats>. Every map represents the total number of visits per user
to a given microservice.

There are some problems, however:

- The map key, which is a String, should be parseable to Long - but it may not be.
You must skip any such faulty entries.
- For some keys, UserStats may be null. You must skip any such faulty entries.
- UserStats has a single field, visitCount, of type Optional<Long>.
A getter for this field is also implemented. This field will never be null -
 however, it might be empty. You must skip any such faulty entries.

Remember that you may receive some invalid input: null map, empty maps, and so on.
Handle it all appropriately and return an empty map.

Assumptions:
- The UserStats class is already implemented. You do not have to write the implementation
of this class as a part of your solution.
Available packages and libraries:
- You may use Java 8 Streams API to implement your solution.

     */
    /*
 Create a result map to store userId → totalVisitCount.
→ Map<Long, Long> result = new HashMap<>();

Return empty result if input is null or empty.

Loop through each map in the array (each map = one microservice's data).
→ for (Map<String, UserStats> map : visits)

Skip if the map is null.

Loop through each entry in the map (each entry = one user).
→ for (Map.Entry<String, UserStats> entry : map.entrySet())

Get the key and value.
→ String key = entry.getKey();
→ UserStats value = entry.getValue();

Try to parse the key to Long.
→ Long userId = Long.parseLong(key);

Skip if value is null or visitCount is not present.
→ if (value == null || !value.getVisitCount().isPresent()) continue;

Get the visit count from UserStats.
→ long count = value.getVisitCount().get();

Add the count to existing value in result map.
→ result.put(userId, result.getOrDefault(userId, 0L) + count);

Return the final result map.


     */
    //method returns a map key is a user id, value is the total visit count
    public Map<Long, Long> result(Map<String, UserStats>[] visits) {  // method  name is result
        //this method has one parameter as a map, it is an array of maps .
        // Each map comes from one microservise  and has a string key and userstats value which holds the visit count==> visits name of parameter

        Map<Long, Long> result = new HashMap<>(); // I Created an empty map called result. It will store user ID → total visit count.
        if (visits == null || visits.length == 0) { //null (means: no data), or  length is 0 (means: empty array)
            return result; //then return the empty result.
        }

        for (Map<String, UserStats> map : visits) { //For each map inside the visits array:
            if (map == null) continue;// If the map is null, skip it and move to the next one.

            for (Map.Entry<String, UserStats> entry : map.entrySet()) { //Go through each entry in the map.
                // Each entry has: a key (user ID as a String) a value (user’s visit stats)
                String key = entry.getKey(); //Save the key in a variable called key.
                UserStats value = entry.getValue(); //Save the value in a variable called value.

                try { //Try means: Try to do this code. If there is an error, don't stop the program; just skip this part.
                    Long userId = Long.parseLong(key); //We try to convert the string key to a Long number called userId.
                    if (value == null || !value.getVisitCount().isPresent()) continue; //If value (UserStats) is null, skip this user.
                    //If visitCount inside value is not present (empty), skip this user.
                    //isPresent() checks if an Optional contains a value. If it has a value → returns true. If empty → returns false.

                    long count = value.getVisitCount().get(); //Get the count from value.getVisitCount() (since we know it’s present).
                    // Add this count to the existing value for userId in the result map.
                    result.put(userId, result.getOrDefault(userId, 0L) + count);//If userId is not already in result,
                    // use 0 as the starting value. //Put the updated total back into the result map.

                } catch (NumberFormatException e) {//The catch block is empty, which means if Long.parseLong(key) fails (throws NumberFormatException),
                    // just ignore and continue.

                }
            }
        }
        return result; //After all loops finish, return the result map.



    }
}

