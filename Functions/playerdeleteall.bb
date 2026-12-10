Function playerdeleteall%()
    Local local0.player
    For local0 = Each player
        playerdelete(local0)
    Next
    Return $00
End Function
