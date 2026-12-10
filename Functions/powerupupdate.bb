Function powerupupdate%()
    Local local0.powerup
    Local local1#
    For local0 = Each powerup
        local1 = (sin((((Float millisecs()) / 10.0) + (Float local0\Field7))) * 1.0)
        positionentity(local0\Field3, local0\Field0, ((3.0 + local0\Field1) + local1), local0\Field2, $00)
        If (local0\Field5 = $01) Then
            If (millisecs() > local0\Field6) Then
                local0\Field5 = $00
                showentity(local0\Field3)
                showentity(local0\Field8)
            EndIf
        EndIf
    Next
    Return $00
End Function
