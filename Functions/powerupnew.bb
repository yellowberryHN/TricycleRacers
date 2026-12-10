Function powerupnew.powerup(arg0%, arg1#, arg2#, arg3#, arg4%)
    Local local0.powerup
    If (powerupcheckhit(arg1, arg2, arg3, 2.0) <> Null) Then
        Return Null
    EndIf
    local0 = (New powerup)
    local0\Field4 = arg0
    local0\Field0 = arg1
    local0\Field1 = arg2
    local0\Field2 = arg3
    powerupaddto(local0)
    If (arg4 = $01) Then
        positionentity(powerupselectcube, local0\Field0, local0\Field1, local0\Field2, $00)
        showentity(powerupselectcube)
    EndIf
    Return local0
    Return Null
End Function
