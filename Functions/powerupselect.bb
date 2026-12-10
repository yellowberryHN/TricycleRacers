Function powerupselect.powerup(arg0%, arg1%, arg2%)
    Local local0%
    Local local1.powerup
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    local0 = camerapick(arg0, (Float arg1), (Float arg2))
    If (local0 <> $00) Then
        For local1 = Each powerup
            local2 = (local1\Field0 - pickedx())
            local3 = (local1\Field1 - pickedy())
            local4 = (local1\Field2 - pickedz())
            local5 = (((local2 * local2) + (local3 * local3)) + (local4 * local4))
            If (16.0 >= local5) Then
                positionentity(powerupselectcube, local1\Field0, local1\Field1, local1\Field2, $00)
                showentity(powerupselectcube)
                Return local1
            EndIf
        Next
    EndIf
    hideentity(powerupselectcube)
    Return Null
    Return Null
End Function
