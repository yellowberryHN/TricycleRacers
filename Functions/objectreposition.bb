Function objectreposition%()
    Local local0.obj
    For local0 = Each obj
        linepick(local0\Field1, 500.0, local0\Field3, 0.0, -600.0, 0.0, 0.0)
        local0\Field1 = pickedx()
        local0\Field2 = pickedy()
        local0\Field3 = pickedz()
        If (local0\Field7 <> Null) Then
            treemove(local0\Field7, local0\Field1, local0\Field2, local0\Field3, $01)
        EndIf
        If (-10.0 > local0\Field2) Then
            objectdelete(local0, $01)
        EndIf
    Next
    objectupdate()
    Return $00
End Function
