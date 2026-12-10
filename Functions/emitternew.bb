Function emitternew.emitter(arg0.emittertype, arg1#, arg2#, arg3#, arg4%, arg5%, arg6#, arg7#, arg8#)
    Local local0.emitter
    local0 = (New emitter)
    local0\Field0 = arg0
    local0\Field2 = arg1
    local0\Field3 = arg2
    local0\Field4 = arg3
    local0\Field5 = arg4
    local0\Field6 = (millisecs() + arg4)
    local0\Field1 = arg5
    If (local0\Field1 <> $00) Then
        local0\Field9 = arg6
        local0\Field10 = arg7
        local0\Field11 = arg8
        tformpoint(arg6, arg7, arg8, local0\Field1, $00)
        local0\Field2 = tformedx()
        local0\Field3 = tformedy()
        local0\Field4 = tformedz()
    EndIf
    Return local0
    Return Null
End Function
