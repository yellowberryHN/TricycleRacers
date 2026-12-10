Function alphaguidelete%(arg0%)
    Local local0.alphagui
    Local local1.alphamenu
    Local local2.alphalayer
    Local local3.alphagadget
    Local local4%
    Local local5.alphatemplate
    Local local6.alphafont
    For local0 = Each alphagui
        If (((local0 = (Object.alphagui arg0)) Or (arg0 = $00)) <> 0) Then
            For local1 = Each alphamenu
                If (local1\Field0 = local0) Then
                    For local2 = Each alphalayer
                        If (local2\Field1 = local1) Then
                            For local3 = Each alphagadget
                                If (local3\Field1 = local2) Then
                                    If (local3\Field17[$00] <> $00) Then
                                        freeentity(local3\Field17[$00])
                                        local3\Field17[$00] = $00
                                    EndIf
                                    If (local3\Field17[$01] <> $00) Then
                                        freeentity(local3\Field17[$01])
                                        local3\Field17[$01] = $00
                                    EndIf
                                    If (local3\Field17[$02] <> $00) Then
                                        freeentity(local3\Field17[$02])
                                        local3\Field17[$02] = $00
                                    EndIf
                                    If (local3\Field29[$00] <> $00) Then
                                        freeentity(local3\Field29[$00])
                                        local3\Field29[$00] = $00
                                    EndIf
                                    If (local3\Field29[$01] <> $00) Then
                                        freeentity(local3\Field29[$01])
                                        local3\Field29[$01] = $00
                                    EndIf
                                    If (local3\Field29[$02] <> $00) Then
                                        freeentity(local3\Field29[$02])
                                        local3\Field29[$02] = $00
                                    EndIf
                                    If (local3\Field29[$03] <> $00) Then
                                        freeentity(local3\Field29[$03])
                                        local3\Field29[$03] = $00
                                    EndIf
                                    If (local3\Field21 <> $00) Then
                                        freeentity(local3\Field21)
                                    EndIf
                                    For local4 = $00 To $02 Step $01
                                        If (local3\Field15[local4] <> Null) Then
                                            If (local3\Field15[local4]\Field6 <> $00) Then
                                                freetexture(local3\Field15[local4]\Field6)
                                            EndIf
                                            If (local3\Field15[local4]\Field23 <> $00) Then
                                                freeimage(local3\Field15[local4]\Field23)
                                            EndIf
                                            If (local3\Field15[local4]\Field24 <> $00) Then
                                                freeimage(local3\Field15[local4]\Field24)
                                            EndIf
                                            Delete local3\Field15[local4]
                                        EndIf
                                    Next
                                    For local4 = $00 To $02 Step $01
                                        If (local3\Field18[local4] <> Null) Then
                                            If (local3\Field18[local4]\Field6 <> $00) Then
                                                freetexture(local3\Field18[local4]\Field6)
                                            EndIf
                                            If (local3\Field18[local4]\Field23 <> $00) Then
                                                freeimage(local3\Field18[local4]\Field23)
                                            EndIf
                                            If (local3\Field18[local4]\Field24 <> $00) Then
                                                freeimage(local3\Field18[local4]\Field24)
                                            EndIf
                                            Delete local3\Field18[local4]
                                        EndIf
                                    Next
                                    Delete local3
                                EndIf
                            Next
                            Delete local2
                        EndIf
                    Next
                    Delete local1
                EndIf
            Next
            For local5 = Each alphatemplate
                If (local5\Field0 = local0) Then
                    If (local5\Field6 <> $00) Then
                        freetexture(local5\Field6)
                    EndIf
                    Delete local5
                EndIf
            Next
            For local6 = Each alphafont
                If (local6\Field0 = local0) Then
                    For local4 = $00 To $FF Step $01
                        If (local6\Field5[local4] <> $00) Then
                            freeentity(local6\Field5[local4])
                        EndIf
                    Next
                    If (local6\Field13 <> $00) Then
                        freeimage(local6\Field13)
                    EndIf
                    Delete local6
                EndIf
            Next
            Delete local0
        EndIf
    Next
    Return $00
End Function
