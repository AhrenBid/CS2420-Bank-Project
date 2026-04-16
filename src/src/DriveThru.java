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
public class DriveThru
{
    // list of custmers waiting in queue
    private ArrayList<Customer>[] customersWaiting; // should have one List for each teller, plus one for the feeder queue.
    
    // list of customers that have gone through the queue
    private ArrayList<Customer> customersFinished;
    
    // list of tellers
    private ArrayList<Teller> tellers;
    
    private int numTellers;
    
    private int TQLength; // intermediate teller queue length
    
    // code
    // LTxCxWx = load teller x, spent x cycles with customer, customer waited x time in total 
    private StringBuilder actions;
    
    /// constructor
    /// @param customers    list of customers to add to the wait list
    /// @param numTellers   the number of tellers used
    public DriveThru(ArrayList<Customer> customers, int numTellers, int tellerQueueLength)
    {
        // no actions have been taken
        actions = null;
        
        this.numTellers = numTellers;
        this.TQLength = tellerQueueLength;
        
        this.customersWaiting = (ArrayList<Customer>[]) new ArrayList[numTellers +1];
        
        // the last index is reserved for the feeder queue. the other indices correlate to the numbered tellers
        this.customersWaiting[numTellers] = new ArrayList<Customer>(customers); 
        
        // load the customers into the waiting list
        this.customersWaiting[numTellers] = (new ArrayList(customers));
        
        // load numTellers tellers into the list of tellers
        for(int i = 0; i < numTellers; i++)
        {
           tellers.add(new Teller());   
        }
        
    }
    
    /// load next into the waiting list (replacing all of the customers already in there)
    /// @param next     list of new customers to replace the old
    public void newCustomers(ArrayList<Customer> next)
    {
        for(ArrayList<Customer> current : customersWaiting)
        {
            current.clear(); // clear every customer waiting
        }
        customersWaiting[tellers.size()] = new ArrayList<Customer>(next); // load the last index with the feeder queue
    }
    
    /// begin the simulation 
    /// @return begin   list of customers who have gone through the queue
    public ArrayList<Customer> begin()
    {
        /*
            summary of algorithm
        
            load all teller queues with customers from the customers wait list
        
            do 
        
                for each teller, if the customer is finished, offload the old customer and take on a new one from the teller queue,
                load anoher customer into that teller queue, 
                the old customer gets an overall wait time linked to the clock I keep track of with Teller.incrementTime(),
                customers are known to be finished by when their tasklength (measured in clk cycles) has been met by, 
                the number of cycles the teller has been busy with them.
        
                for each teller, increment the world clock
        
            while the wait list has people
        
            return list of people who are finished
        */
        
        // initially load customers onto tellers
        // probably couldve just used a regular for loop, but I wrote this before I knew 
        // exactly what I was going to do with the actions string
        
        actions = new StringBuilder();
        
        // add 5 people from the feeder queue into each teller queue
        for(int i = 0; i < customersWaiting.length-1; i++)
        {
                for (int j = 0; j < TQLength; j++)
                {
                    customersWaiting[i].add(customersWaiting[tellers.size()].getFirst()); // add the first person from the feeder queue into the ith teller queue
                    customersWaiting[numTellers].removeFirst(); // remove that customer from the feeder queue
                }
                tellers.get(i).putNewCustomer(customersWaiting[i].getFirst());
                updateActions(i, 0, 0);
        }
        
        Teller current;
        boolean keepGoing = false;
        do 
        {
            // for each teller, if done with customer, offload customer and take new one
            
            for (int i = 0; i < numTellers-1; i++)
            {
                current = tellers.get(i);
                if(current.getClkCyclesOccupied() == current.getCustomer().getTaskLength()) // if finsihed with current customer
                {
                    customersFinished.add(current.getCustomer()); // send the customer to the finished list
                    current.putNewCustomer(customersWaiting[i].getFirst()); // take a new customer from this teller's queue
                    customersWaiting[i].removeFirst(); // remove that customer from the teller queue since it's at the teller
                    customersWaiting[i].add(customersWaiting[numTellers].getFirst()); // get a customer from the feeder queue to replace the one that moved on
                    customersWaiting[numTellers].removeFirst(); // remove the new customer from the feeder queue
                    updateActions(i, customersFinished.getLast().getTaskLength(), customersFinished.getLast().getWaitTime()); // make note of what's happened
                }
            }
            
            // increment the clock for each teller
            for (Teller teller : tellers)
            {
                teller.incrementTime();
            }
            
            // if any of the customers waiting queues still have people, keep going
            keepGoing = false;
            for(ArrayList<Customer> queue : customersWaiting)
            {
                if(!queue.isEmpty())
                    keepGoing = true;
            }
            
        // do this until there are no more customers
        }while(keepGoing);
        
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
