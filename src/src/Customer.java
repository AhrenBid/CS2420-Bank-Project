package src;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ahren
 */
public class Customer
{
    // take length (cycles)
    private final int taskLength;
    
    // total wait time (seconds)
    private int waitTime;
    
    /// constructor, initialises taskLength, initialises wait time to 0
    /// @param taskLength   - length of task (cycles)
    public Customer(int taskLength)
    {
        this.taskLength = taskLength;
        waitTime = 0;
    }
    
    /// get the task length
    /// @return     - length of task (cycles)
    public int getTaskLength()
    {
        return taskLength;
    }
    
    /// get final time waiting
    /// @return waitTime    - total time spent waiting (seconds)
    public int getWaitTime()
    {
        return waitTime;
    }
    
    /// set wait time
    /// @param time     - time spent waiting (seconds)
    public void setWaitTime(int time)
    {
        waitTime = time;
    }
    
}
