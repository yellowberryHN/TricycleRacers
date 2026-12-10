Function lightnew.light(arg0#, arg1#, arg2#, arg3#, arg4%, arg5%, arg6%)
    Local local0.light
    local0 = (New light)
    local0\Field0 = arg0
    local0\Field1 = arg1
    local0\Field2 = arg2
    local0\Field3 = arg3
    local0\Field4 = arg4
    local0\Field5 = arg5
    local0\Field6 = arg6
    local0\Field8 = particlestaticnew(local0\Field0, local0\Field1, local0\Field2, 4.0, 4.0, $FF, $FF, $FF, 1.0)
    Return local0
    Return Null
End Function
