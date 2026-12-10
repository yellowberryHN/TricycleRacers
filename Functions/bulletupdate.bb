Function bulletupdate%()
    Local local0.bullet
    Local local1#
    Local local2#
    Local local3#
    Local local4.player
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    For local0 = Each bullet
        moveentity(local0\Field1, 0.0, 0.0, local0\Field3)
        If ((((entitycollided(local0\Field1, $01) Or entitycollided(local0\Field1, $03)) Or entitycollided(local0\Field1, $04)) Or (millisecs() > local0\Field4)) <> 0) Then
            bulletdelete(local0)
        Else
            local1 = entityx(local0\Field1, $00)
            local2 = entityy(local0\Field1, $00)
            local3 = entityz(local0\Field1, $00)
            For local4 = Each player
                If (local4\Field39 = $00) Then
                    If (local4 <> local0\Field0) Then
                        local5 = (local4\Field14 - local1)
                        local6 = (local4\Field15 - local2)
                        local7 = (local4\Field16 - local3)
                        local8 = (((local5 * local5) + (local6 * local6)) + (local7 * local7))
                        If (4.0 > local8) Then
                            If (rand($63, $01) < $32) Then
                                tformvector(rnd(0.25, 0.35), rnd(0.6, 0.8), 0.0, local4\Field4, $00)
                            Else
                                tformvector((- rnd(0.25, 0.35)), rnd(0.6, 0.8), 0.0, local4\Field4, $00)
                            EndIf
                            local4\Field23 = (local4\Field23 + tformedx())
                            local4\Field24 = (local4\Field24 + tformedy())
                            local4\Field25 = (local4\Field25 + tformedz())
                            bulletdelete(local0)
                            Exit
                        EndIf
                    EndIf
                EndIf
            Next
        EndIf
    Next
    Return $00
End Function
