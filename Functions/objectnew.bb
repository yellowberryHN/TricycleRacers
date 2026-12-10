Function objectnew.obj(arg0%, arg1#, arg2#, arg3#, arg4#, arg5%)
    Local local0.obj
    If (arg0 > maxobjects) Then
        Return Null
    EndIf
    local0 = (New obj)
    local0\Field0 = arg0
    local0\Field1 = arg1
    local0\Field2 = arg2
    local0\Field3 = arg3
    local0\Field5 = arg4
    local0\Field4 = rnd(0.0, 360.0)
    local0\Field6 = arg5
    objectaddto(local0, $00)
    objectupdate()
    positionentity(objselectcube, local0\Field1, local0\Field2, local0\Field3, $00)
    showentity(objselectcube)
    Return local0
    Return Null
End Function
