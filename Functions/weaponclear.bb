Function weaponclear%()
    Local local0%
    For local0 = $00 To $0E Step $01
        If (weaponentity(local0) <> $00) Then
            freeentity(weaponentity(local0))
            weaponentity(local0) = $00
        EndIf
        If (weapontexture(local0) <> $00) Then
            freetexture(weapontexture(local0))
            weapontexture(local0) = $00
        EndIf
    Next
    For local0 = $00 To $04 Step $01
        emittertypedelete(weaponemittertype(local0))
    Next
    weapondeleteall()
    bulletdeleteall()
    Return $00
End Function
