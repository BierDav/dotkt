using System; using System.Collections.Generic; using System.Reflection;
namespace Probe;

public class Holder<T> { public readonly string Name = "held"; public T Value; }

public static class Fields
{
    // The fields that the program references in another instantiation of the class than the one of the object.
    public static string Foreign(object holder)
    {
        var names = new SortedSet<string>(); var module = Assembly.GetEntryAssembly()!.ManifestModule; var type = holder.GetType();
        for (var token = 0x0A000001; ; token++)
        {
            MemberInfo member;
            try { member = module.ResolveMember(token)!; } catch (ArgumentOutOfRangeException) { break; } catch (Exception) { continue; }
            if (member is FieldInfo { DeclaringType: { IsGenericType: true } owner } && owner != type
                && owner.GetGenericTypeDefinition() == type.GetGenericTypeDefinition()) names.Add(member.Name);
        }
        return string.Join(", ", names);
    }
}
