namespace Net;
public static class Api { public static int Call(System.Func<int, int> f) => f == null ? -1 : f(1); }
