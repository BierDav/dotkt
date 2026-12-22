// An awaiter that is a struct and reads its own field after it has scheduled the continuation.
using System;
using System.Runtime.CompilerServices;
using System.Threading;
using System.Threading.Tasks;

namespace Steps;

public sealed class Step
{
    public static readonly ManualResetEventSlim Next = new(false);
    public static readonly ManualResetEventSlim Read = new(false);
    public static string Seen = "";
    readonly int id;

    public Step(int id) => this.id = id;
    public static void Reset() { Next.Reset(); Read.Reset(); Seen = ""; }

    public Awaiter GetAwaiter() => new(id);

    public struct Awaiter : INotifyCompletion
    {
        readonly int id;
        public Awaiter(int id) => this.id = id;
        public bool IsCompleted => false;
        public void GetResult() { }

        public void OnCompleted(Action continuation)
        {
            if (id == 1) { Next.Set(); Read.Wait(5000); continuation(); return; }   // the awaiter of the second iteration
            int before = id;
            ThreadPool.QueueUserWorkItem(_ => continuation());
            Seen = Next.Wait(5000) ? $"{before} then {id}" : "no overlap";
            Read.Set();
        }
    }

    public static async Task CSharp() { for (int i = 0; i < 2; i++) await new Step(i); }
}
