/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;

import java.util.ArrayList;

/**
 *
 * @author Ahren
 */
public class IndoorQueue
{
    // list of custmers waiting in queue
    ArrayList<Customer> customersWaiting;
    
    // list of customers that have gone through the queue
    ArrayList<Customer> customersFinished;
    
    // list of tellers
    ArrayList<Teller> tellers;
    
    // code
    // LTxCxWx = load teller x, spent x cycles with customer, customer waited x time in total 
    private StringBuilder actions;
    
    /// constructor
    /// @param customers    list of customers to add to the wait list
    /// @param numTellers   the number of tellers used
    public IndoorQueue(ArrayList<Customer> customers, int numTellers)
    {
        // no actions have been taken
        actions = null;
        
        // load the customers into the waiting list
        this.customersWaiting = new ArrayList(customers);
        customersFinished = new ArrayList<>();
        
        
        // load numTellers tellers into the list of tellers
        tellers = new ArrayList<>();
        for(int i = 0; i < numTellers; i++)
        {
           tellers.add(new Teller());   
        }
        
    }
    
    /// load next into the waiting list (replacing all of the customers already in there)
    /// @param next     list of new customers to replace the old
    public void newCustomers(ArrayList<Customer> next)
    {
        customersWaiting = new ArrayList(next);
    }
    
    /// begin the simulation 
    /// @return begin   list of customers who have gone through the queue
    public ArrayList<Customer> begin()
    {
        /*
            summary of algorithm
        
            load all tellers with customers from the customers wait list
        
            do 
        
                for each teller, if the customer is finished, offload the old customer and take on a new one
                the old customer gets an overall wait time linked to the clock I keep track of with Teller.incrementTime()
                customers are known to be finished by when their tasklength (measured in clk cycles) has been met by 
                the number of cycles the teller has been busy with them.
        
                for each teller, increment the world clock
        
            while the wait list has people
        
            return list of people who are finished
        */
        
        // initially load customers onto tellers
        // probably couldve just used a regular for loop, but I wrote this before I knew 
        // exactly what I was going to do with the actions string
        
        actions = new StringBuilder();
        
        int tellerNum = 0;
        for(Teller current : tellers)
        {
                current.putNewCustomer(customersWaiting.get(0));
                customersWaiting.remove(0);
                updateActions(tellerNum, 0, 0);
                tellerNum++;
        }
        
        do 
        {
            // for each teller, if done with customer, offload customer and take new one
            tellerNum = 0;
            for (Teller current : tellers)
            {
                if(current.getClkCyclesOccupied() == current.getCustomer().getTaskLength())
                {
                    customersFinished.add(current.getCustomer());
                    current.putNewCustomer(customersWaiting.get(0));
                    customersWaiting.remove(0);
                    updateActions(tellerNum, customersFinished.getLast().getTaskLength(), customersFinished.getLast().getWaitTime());
                    tellerNum++;
                }
            }
            
            // increment the clock for each teller
            for (Teller current : tellers)
            {
                current.incrementTime();
            }
            
        // do this until there are no more customers
        }while(!customersWaiting.isEmpty());
        
        // return the list of finished customers
        return new ArrayList(customersFinished);
        
    }
    
    /// LTxCxWx - Load Teller x with new customer, Teller was busy x cycles, Customer waited x time
    /// @param tellerNum    identify which teller based on index inside of tellers array
    /// @param cycles       cycles busy
    /// @param waitTime     total time the customer waited
    private void updateActions(int tellerNum, int cycles, int waitTime)
    {
        actions.append(String.format("LT%dC%dW%d", tellerNum, cycles, waitTime));
    }
    
    /// LTxCxWx     - Load Teller x with new customer, Teller was busy x cycles, Customer waited x time
    /// LT0C5W75    - loading teller 0, spent 5 cycles working with last customer, that customer spent 75 seconds in total in the queue
    /// @return actionsString   - chronological list of actions taken
    public String getActions()
    {
        return actions.toString();
    }
    
}
