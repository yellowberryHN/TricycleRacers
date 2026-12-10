Function bulletnew.bullet(arg0.player, arg1#, arg2#, arg3#, arg4#, arg5#, arg6#, arg7.emittertype, arg8#, arg9%)
    Local local0.bullet
    local0 = (New bullet)
    local0\Field0 = arg0
    local0\Field1 = createpivot($00)
    local0\Field2 = emitternew(arg7, arg1, arg2, arg3, $00, local0\Field1, 0.0, 0.0, 0.0)
    positionentity(local0\Field1, arg1, arg2, arg3, $00)
    rotateentity(local0\Field1, arg4, arg5, arg6, $00)
    local0\Field3 = arg8
    local0\Field4 = (millisecs() + arg9)
    entityradius(local0\Field1, 0.05, 0.0)
    entitytype(local0\Field1, $02, $00)
    Return local0
    Return Null
End Function
