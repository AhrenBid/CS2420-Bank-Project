/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;

/**
 *
 * @author Ahren
 */
public class Teller
{
    // time since start (seconds) 
    private int currentTime;
    
    // 15 seconds per clock cycle
    private int clkCyclesOccupied;
    
    // current customer loaded up
    private Customer current;
    
    /// constructor, takes no params, initialises fields
    /// currentTime         = 0
    /// clkCyclesOccupied   = 0
    /// current             = null
    public Teller()
    {
        currentTime         = 0;
        clkCyclesOccupied   = 0;
        current             = null;
    }
    
    /// load a new customer onto the teller, update old customer wait time, reset clk cycles occupied
    /// @param next     - the new customer to be loaded
    public void putNewCustomer(Customer next)
    {
        if (current == null)
        {
            current = next;
            clkCyclesOccupied = 0;
        }
        else if (clkCyclesOccupied >= current.getTaskLength())
        {
            current.setWaitTime(currentTime);
            current = next;
            clkCyclesOccupied = 0;
        }

        else
            throw new IllegalArgumentException("Teller was still busy");
    }
    
    /// incremnent the clock for this teller
    /// currentTime       += 15
    /// clkCyclesOccupied += 1
    public void incrementTime()
    {
        currentTime += 15; // representative of seconds
        clkCyclesOccupied += 1;
    }
    
    /// @return clkCyclesOccupied   - the number of clock cycles spent with the current customer
    public int getClkCyclesOccupied()
    {
        return clkCyclesOccupied;
    }
    
    /// @return current     - return the current customer being dealt with (not memory safe))
    public Customer getCustomer()
    {
        return current;
    }
    
}
