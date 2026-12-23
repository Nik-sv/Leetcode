class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        

        // Mann lo luch log ticket counter pe line mai kahde hai 

        // tumhe ek array diya  -> tickets = [2,3,2]  , k = 2
        //     Output = 6

        //  Iska matlab hai

        //  -> Person 0 ko 2 tickets chiye
        //  -> Person 1 ko 3 ticket chiye 
        //  -> Person 2 ko 2 ticket chiye
        //  ----> Humein person number 2 ka total waiting time calculate karna hai .

        //  Important rule:- 

        // 1.  Har person 1 baar mai ek ticket karid sakta hai 
        // 2.  Ek ticket karidne mai 1 secoand lagta hai 
        // 3.  Agar kisi person k tickets abhi bhi pending hai, tho who line k last mai chala jayega.
        // 4.  Agar uske saare tickets complete ho gaye, tho line se bahar ho hayega. 


        //  Secoand    ||   Person   || Remaning tickets
        //   1         ||     P0     ||   [1,3,2]
        //   2         ||     p1     ||   [1,2,2]
        //   3         ||     p2     ||   [1,2,1]
        //   4         ||     P0     ||   [0,2,1]
        //   5         ||     P1     ||   [0,2,1]
        //   6         ||     P2 -> k    ||   [0,1,0]

        // At time 6, person at index 2 finishes buying ticket



        //  Algorithm 

        //1. Ek Queue create karo aur sabhi persons k indexes insert karo.
        //2. time = 0 initialize karo 
        //3. Queue k front se person ko remove karo 
        //4. Uske remaning tickets 1 se decrease karo 
        //5. time ko 1 se increase karo 
        // 6. Agar ticket remaning hai, tho person ko queue ke rear main isert karo 
        // 7. Check karo ki person k hai aur uske tickets complete ho gaye hain ya nahi 
        // 8. Agar hann, tho total time return kardo; otherwise process continue rakho.


        // Psuedo Code 

        //  Create a empty Queue

        //  For i = 0 TO length(ticket) - 1:
        //       Insert i into Queue
         
        //  SET time = 0

        //  While Queue is not empty:
           
        //    person = REMOVE front element from queue

        //    ticket[person] = ticket[person] - 1

        //    time = time + 1

        //    IF tickets[person] > 0:
        //         INSERT person at rear of Queue
            
        //     IF person == k tickets[person] == 0:
        //       RETUERN time
           
        //    RETURN time



        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < tickets.length; i++) {
            q.offer(i);
        }

        int time = 0;

        while(!q.isEmpty()) {

            int person = q.poll();
            
            tickets[person]--;

            time++;

            if(tickets[person] > 0) {
                q.offer(person);
            }

            if (person == k && tickets[person] == 0) {
                return time;
            }

        }


        return time;



    }
}