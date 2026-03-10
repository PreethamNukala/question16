# Log Analysis

## Problem

The task is to analyze a log file containing system activity records. Each log entry follows the format:

timestamp,user_id,action

Example:

10:01,user1,login  
10:03,user2,search  
10:05,user1,purchase  
10:07,user2,search  
10:10,user3,login  

The goal is to process the log file and compute:

1. The most active user (the user who performed the highest number of actions)
2. The most common action across all logs

The solution should work efficiently even when the log file contains a very large number of entries.

---

## Approach

The program reads the log file line by line to ensure that large log files can be handled efficiently without loading the entire dataset into memory.

For each log entry, the line is split into three parts: timestamp, user ID, and action. The program keeps track of how many actions each user performs and how many times each action occurs.

Two maps are used to maintain these counts. One map tracks user activity, while the other tracks action frequency.

After processing the entire file, the program scans through these counts to determine which user has the highest number of actions and which action occurs most frequently.

---

## Data Structures Used

### HashMap

A HashMap is used to store counts efficiently.

- One HashMap tracks how many actions each user performs.
- Another HashMap tracks how many times each action appears.

HashMaps allow fast updates and lookups, making them suitable for large-scale log processing.

---

## Algorithm

1. Open the log file and read it line by line.
2. Split each log entry using the comma delimiter.
3. Extract the user ID and action from the log entry.
4. Update the count of actions for the user.
5. Update the count of occurrences for the action.
6. After processing all logs, find the user with the highest action count.
7. Find the action with the highest occurrence.
8. Print the results.

---

## Complexity Analysis

Time Complexity: O(n)

Each log entry is processed once.

Space Complexity: O(n)

Counts are stored for each unique user and action.

---

## Running the Program

1. Place the log file in the same directory as the program.

The file name used in the program is:

logs.txt

2. Compile the program
