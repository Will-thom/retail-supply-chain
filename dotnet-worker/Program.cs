using System;
class Program {
    static void Main() {
        Console.WriteLine(".NET Worker started!");
        while(true) System.Threading.Thread.Sleep(10000);
    }
}
