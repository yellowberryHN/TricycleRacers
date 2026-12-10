Function editorpoint%(arg0%, arg1#, arg2#, arg3#)
    Local local0#
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    local0 = (entityx(arg0, $00) - arg1)
    local1 = (entityy(arg0, $00) - arg2)
    local2 = (entityz(arg0, $00) - arg3)
    local3 = sqr(((local0 * local0) + (local2 * local2)))
    local4 = atan2(local1, local3)
    local5 = atan2(local0, (- local2))
    rotateentity(arg0, local4, local5, entityroll(arg0, $00), $00)
    Return $00
End Function
