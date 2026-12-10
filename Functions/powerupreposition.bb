Function powerupreposition%()
    Local local0.powerup
    Local local1%
    For local0 = Each powerup
        local1 = linepick(local0\Field0, 500.0, local0\Field2, 0.0, -600.0, 0.0, 0.0)
        If (local1 <> $00) Then
            If (local1 = track) Then
                local0\Field0 = pickedx()
                local0\Field1 = pickedy()
                local0\Field2 = pickedz()
                positionentity(local0\Field3, local0\Field0, local0\Field1, local0\Field2, $00)
            Else
                powerupdelete(local0)
            EndIf
        Else
            powerupdelete(local0)
        EndIf
    Next
    Return $00
End Function
