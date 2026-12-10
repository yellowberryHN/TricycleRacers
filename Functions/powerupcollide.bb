Function powerupcollide.powerup(arg0#, arg1#, arg2#, arg3#)
    Local local0.powerup
    local0 = powerupcheckhit(arg0, arg1, arg2, arg3)
    If (local0 <> Null) Then
        hideentity(local0\Field3)
        hideentity(local0\Field8)
        local0\Field5 = $01
        local0\Field6 = (millisecs() + $7D0)
        emitternew(powerupemittertype($00), entityx(local0\Field3, $01), entityy(local0\Field3, $01), entityz(local0\Field3, $01), $1F4, $00, 0.0, 0.0, 0.0)
        Return local0
    Else
        Return Null
    EndIf
    Return Null
End Function
