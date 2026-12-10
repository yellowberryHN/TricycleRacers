Function beziernew.bezier(arg0#, arg1#, arg2#, arg3#, arg4#, arg5#, arg6#, arg7#)
    Local local0.bezier
    local0 = (New bezier)
    local0\Field0[$00] = arg0
    local0\Field2[$00] = arg1
    local0\Field0[$01] = arg4
    local0\Field2[$01] = arg5
    local0\Field0[$02] = arg2
    local0\Field2[$02] = arg3
    local0\Field0[$03] = arg6
    local0\Field2[$03] = arg7
    bezieraddto(local0)
    bezierconnect()
    Return local0
    Return Null
End Function
