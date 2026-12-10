Function bulletdeleteall%()
    Local local0.bullet
    For local0 = Each bullet
        bulletdelete(local0)
    Next
    Return $00
End Function
