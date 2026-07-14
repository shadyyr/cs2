/**
 * Project: Interval Scheduling Utility
 * File: SingleRoomScheduler.java
 * Description: Solves the Single Room Meeting Scheduling Problem using a Greedy Approach.
 *              Maximizes the total number of non-overlapping meetings scheduled in a single room.
 * Time Complexity: O(N log N) due to sorting.
 * Space Complexity: O(N) to store encapsulated meeting details.
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Model class representing a meeting instance.
 * Implements Comparable to enable native sorting by end time.
 */
class Meeting implements Comparable<Meeting> {
    long start; // Epoch timestamp (seconds or milliseconds)
    long end;   // Epoch timestamp (seconds or milliseconds)
    int pos;    // Original 1-indexed position of the meeting

    Meeting(long start, long end, int pos) {
        this.start = start;
        this.end = end;
        this.pos = pos;
    }

    /**
     * Primary greedy criterion: Sort meetings by earliest finish time.
     * Uses Long.compare to prevent arithmetic underflow/overflow bugs.
     */
    @Override
    public int compareTo(Meeting other) {
        return Long.compare(this.end, other.end);
    }
}

public class SingleRoomScheduler {

    /**
     * Finds the maximum number of non-overlapping meetings that can fit in one room.
     * 
     * @param start Array of meeting start epoch times
     * @param end Array of meeting end epoch times
     * @return List of 1-indexed positions of selected meetings
     */
    public static List<Integer> maxMeetings(long[] start, long[] end) {
        List<Meeting> meetings = new ArrayList<>();
        
        // Step 1: Encapsulate input arrays into Meeting objects
        for (int i = 0; i < start.length; i++) {
            meetings.add(new Meeting(start[i], end[i], i + 1));
        }

        // Step 2: Sort meetings chronologically by their end times
        Collections.sort(meetings);

        List<Integer> selectedMeetings = new ArrayList<>();
        
        // Step 3: Greedily pick the first meeting (earliest finish time)
        selectedMeetings.add(meetings.get(0).pos);
        long lastEndTime = meetings.get(0).end;

        // Step 4: Iterate through remaining meetings and select non-overlapping ones
        for (int i = 1; i < meetings.size(); i++) {
            // Check if current meeting starts after or exactly when the last one ended
            if (meetings.get(i).start >= lastEndTime) {
                selectedMeetings.add(meetings.get(i).pos);
                lastEndTime = meetings.get(i).end; // Update room availability time
            }
        }

        return selectedMeetings;
    }

    public static void main(String[] args) {
        // Example test case using mock Unix epoch timestamps
        long[] startTimes = {1710000000L, 1710003600L, 1710000000L, 1710010800L};
        long[] endTimes =   {1710003600L, 1710007200L, 1710014400L, 1710014400L};

        List<Integer> result = maxMeetings(startTimes, endTimes);
        
        System.out.println("Maximum meetings scheduled. Meeting numbers: " + result);
    }
}