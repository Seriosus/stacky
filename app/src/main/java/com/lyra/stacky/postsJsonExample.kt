package com.lyra.stacky

import com.lyra.stacky.components.user.dto.EntityIn
import com.lyra.stacky.polymorphic.getSerializer
import com.lyra.stacky.postsComponent.CoolState
import com.lyra.stacky.postsComponent.Post
import com.lyra.stacky.postsComponent.PostDetail
import com.lyra.stacky.postsComponent.UserCoolState
import com.lyra.stacky.postsComponent.UserPost
import kotlinx.serialization.builtins.ListSerializer


val longLorem = """
    Lorem ipsum dolor sit amet, consectetur adipiscing elit.
    Sed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.
    Cras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.
    Proin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.
    Duis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.
    Pellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.
    Praesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.
    Vestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;
    Aliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.
    Ut velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.
    Nulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.
    Pellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.
    Integer quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.
    Morbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.
    Mauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.
    Aliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.
    Fusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.
    Nullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.
    Aliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.
    Aliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.
    Donec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.
    Aliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.
    Cras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.
    Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.
    In hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.
    Fusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.
    Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.
    Vivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.
    Maecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.
    Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.
    Felis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.
    Nullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.
    Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.
    Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.
    Fusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.
    Vestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.
    Donec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.
    Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.
    Maecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.
    Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.
    Felis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.
    Nullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.
    Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.
""".trimIndent()
val postsJson = """[
    {
    "user": {
      "id": "4",
      "username": "lana",
      "auth": {
        "type": "email",
        "email": "lana@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1620307813776-d11c11723100",
      "createdAt": 1722870000000
    },
    "myReactions": {
      "post": "COOL",
      "comments": [
        {
          "id": "12345",
          "coolState": "COOL"
        },
        {
          "id": "1234",
          "coolState": "NOT_COOL"
        }
      ]
    },
    "post": {
      "id": "000",
      "userId": "4",
      "caption": "More often I feel colour getting back",
      "timestamp": 1754500000000,
      "photoBackground": null,
      "coolStatesCount": [
        {
          "coolState": "COOL",
          "count": 2145893
        },
        {
          "coolState": "NOT_COOL",
          "count": 38483293
        }
      ],
      "userCoolStates": [
        {
          "userId": "1",
          "state": "COOL"
        },
        {
          "userId": "2",
          "state": "NOT_COOL"
        },
        {
          "userId": "3",
          "state": "COOL"
        },
        {
          "userId": "4",
          "state": "COOL"
        },
        {
          "userId": "5",
          "state": "COOL"
        },
        {
          "userId": "6",
          "state": "NOT_COOL"
        }
      ]
    },
    "media": [],
    "comments": [
      {
          "id": "12345",
          "user": {
              "id": "4",
              "username": "lana",
              "auth": {
                "type": "email",
                "email": "lana@thedomain.com"
              },
              "userAvatarUrl": "https://images.unsplash.com/photo-1620307813776-d11c11723100",
              "createdAt": 1722870000000
          },
          "comment": "$longLorem",
          "replyingTo": null,
          "userCoolStates": [],
          "createdAt": 1234567890,
          "updatedAt": 1234567890
      },
      {
          "id": "1234",
          "user": {
              "id": "5",
              "username": "coder7",
              "auth": {
                "type": "email",
                "email": "coder7@thedomain.com"
              },
              "userAvatarUrl": "https://images.unsplash.com/photo-1534125956906-1941fd729155",
              "createdAt": 1722870000000
          },
          "comment": "This is a very short comment",
          "replyingTo": null,
          "userCoolStates": [],
          "createdAt": 1234567890,
          "updatedAt": 1234567890
      },
      {
          "id": "12345",
          "user": {
              "id": "5",
              "username": "coder7",
              "auth": {
                "type": "email",
                "email": "coder7@thedomain.com"
              },
              "userAvatarUrl": "https://images.unsplash.com/photo-1534125956906-1941fd729155",
              "createdAt": 1722870000000
          },
          "comment": "tiny comment",
          "replyingTo": null,
          "userCoolStates": [],
          "createdAt": 1234567890,
          "updatedAt": 1234567890
      },{
          "id": "12345",
          "user": {
              "id": "5",
              "username": "coder7",
              "auth": {
                "type": "email",
                "email": "coder7@thedomain.com"
              },
              "userAvatarUrl": "https://images.unsplash.com/photo-1534125956906-1941fd729155",
              "createdAt": 1722870000000
          },
          "comment": "This is probably a not-very-long comment but instead it is like a moderate comment overall the other comments",
          "replyingTo": null,
          "userCoolStates": [],
          "createdAt": 1234567890,
          "updatedAt": 1234567890
      }
    ]
  },
  {
    "user": {
      "id": "4",
      "username": "lana",
      "auth": {
        "type": "email",
        "email": "lana@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1620307813776-d11c11723100",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "00",
      "userId": "4",
      "caption": "$longLorem",
      "timestamp": 1704067200000,
      "photoBackground": null
    },
    "media": [],
    "comments": []
  },
  {
    "user": {
      "id": "4",
      "username": "lana",
      "auth": {
        "type": "email",
        "email": "lana@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1620307813776-d11c11723100",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "0000",
      "userId": "4",
      "caption": "$longLorem",
      "timestamp": 1704067200000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e"
      }
    },
    "media": [
      {
        "id": "cd038907-abd3-4a5a-a145-acce2420dc0e",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      },
      {
        "id": "124567456",
        "url": "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
        "type": "VIDEO"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "4",
      "username": "lana",
      "auth": {
        "type": "email",
        "email": "lana@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1620307813776-d11c11723100",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "0",
      "userId": "4",
      "caption": "Every like a hit, every comment a shot of dopamine.",
      "timestamp": 1704067200000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e"
      }
    },
    "media": [
      {
        "id": "cd038907-abd3-4a5a-a145-acce2420dc0e",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "5",
      "username": "coder7",
      "auth": {
        "type": "email",
        "email": "coder7@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1534125956906-1941fd729155",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "1",
      "userId": "5",
      "caption": "I post, therefore I am... or at least I exist here.",
      "timestamp": 1704067260000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2"
      }
    },
    "media": [
      {
        "id": "c92392cc-abc2-4ab5-bd7f-317d5f6dbc44",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "ba6e36d0-35d6-43c7-908f-a07f065e80b8",
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "5",
      "username": "coder7",
      "auth": {
        "type": "email",
        "email": "coder7@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1534125956906-1941fd729155",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "2",
      "userId": "5",
      "caption": "Silence echoes louder when you're not around to hear it.",
      "timestamp": 1704067320000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d"
      }
    },
    "media": [
      {
        "id": "10f6663f-079f-4d46-9c3f-b70890b234c7",
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
        "type": "IMAGE"
      },
      {
        "id": "7b6a3ec5-df62-471d-b3e8-20424f0bfa2e",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "b8a9784d-00b6-40c4-a4fd-be39231c88f3",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      },
      {
        "id": "124567456",
        "url": "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4",
        "type": "VIDEO"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "2",
      "username": "adrianna",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573168778680"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1634567206025-8854493d5fea",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "3",
      "userId": "2",
      "caption": "I post, therefore I am... or at least I exist here.",
      "timestamp": 1704067380000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d"
      }
    },
    "media": [
      {
        "id": "3931c094-795f-4d11-9fbf-06d803189133",
        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
        "type": "IMAGE"
      },
      {
        "id": "65b7aafd-b8b6-43a7-bff0-8339cbcefc6f",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "69e68eac-49c2-4592-b545-67e8ad25d1f4",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      },
      {
        "id": "d70c1af5-176d-48d5-b317-4de086ba9fde",
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "4",
      "username": "lana",
      "auth": {
        "type": "email",
        "email": "lana@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1620307813776-d11c11723100",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "4",
      "userId": "4",
      "caption": "Every like a hit, every comment a shot of dopamine.",
      "timestamp": 1704067440000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2"
      }
    },
    "media": [
      {
        "id": "265b4b7e-7e08-4aab-9f9b-3c268ac2609f",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "0b18796a-8967-453f-93cf-3b315071aa32",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "1c645102-12d2-4e2f-97a2-801c925fe5cc",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      },
      {
        "id": "b7de16e1-a056-4cee-9623-4c2227b13599",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "5",
      "username": "coder7",
      "auth": {
        "type": "email",
        "email": "coder7@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1534125956906-1941fd729155",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "5",
      "userId": "5",
      "caption": "Wrapped in moonlight, hiding from the truth I never speak.",
      "timestamp": 1704067500000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085"
      }
    },
    "media": [
      {
        "id": "a837fff0-d051-46a5-a630-5a13ac5f5e5f",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      },
      {
        "id": "1674261f-f667-4d9b-8765-8af1edfa09bf",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "95d285e6-f7c7-4632-b357-f1d21494bfdc",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      },
      {
        "id": "4f62cfee-a3c3-4f61-9300-fc343b67be90",
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
        "type": "IMAGE"
      },
      {
        "id": "24772a21-92d6-4911-be15-954c112e7170",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "4",
      "username": "lana",
      "auth": {
        "type": "email",
        "email": "lana@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1620307813776-d11c11723100",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "6",
      "userId": "4",
      "caption": "Wrapped in moonlight, hiding from the truth I never speak.",
      "timestamp": 1704067560000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085"
      }
    },
    "media": [
      {
        "id": "8d6f870f-9a8a-44d4-b691-73db6ddf92dc",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      },
      {
        "id": "0c877a83-d461-436e-a526-45dab2b0c9db",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      },
      {
        "id": "6d561701-cf36-481e-a7f1-4afc23d7ba2a",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      },
      {
        "id": "1bc5099e-e4c9-47ba-a836-6d642cf56ddb",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      },
      {
        "id": "62b85bac-c2f9-4b7d-bd51-a68615d2b92d",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "9b7c7851-1836-4532-b3f1-8c6e070d5f2b",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "f6a6b7ee-d750-479f-bc18-1e1d3bc734a5",
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "2",
      "username": "adrianna",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573168778680"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1634567206025-8854493d5fea",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "7",
      "userId": "2",
      "caption": "Faking smiles and chasing likes, just another night online.",
      "timestamp": 1704067620000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759"
      }
    },
    "media": [
      {
        "id": "84c0416c-41d2-42b1-bccf-ef22e211ae63",
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
        "type": "IMAGE"
      },
      {
        "id": "488dc3d7-715b-4b38-ba0c-2fba90c5ba49",
        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
        "type": "IMAGE"
      },
      {
        "id": "2c23e639-956a-4768-8365-0557befc32ae",
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
        "type": "IMAGE"
      },
      {
        "id": "0cdbc1bb-7326-4656-96be-10d6bb47e1aa",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      },
      {
        "id": "18cb2c80-77b5-48e8-a250-571641a4a3e8",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "1",
      "username": "layla",
      "auth": {
        "type": "totp",
        "secret": "test-secret",
        "issuer": "test-issuer",
        "qrCode": "test-qr-code"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1740252117027-4275d3f84385",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "8",
      "userId": "1",
      "caption": "Faking smiles and chasing likes, just another night online.",
      "timestamp": 1704067680000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2"
      }
    },
    "media": [
      {
        "id": "f343ceda-fd9c-4e92-a948-c728867cc0f1",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "e7220180-12d3-40e0-81db-4d22394f3156",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "c5eb0926-2c89-4bb3-b302-8860f7d390e1",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      },
      {
        "id": "534e232d-3a57-404c-b549-c64cf7886297",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "1",
      "username": "layla",
      "auth": {
        "type": "totp",
        "secret": "test-secret",
        "issuer": "test-issuer",
        "qrCode": "test-qr-code"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1740252117027-4275d3f84385",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "9",
      "userId": "1",
      "caption": "Lost in the rhythm, dancing with my thoughts under neon lights.",
      "timestamp": 1704067740000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2"
      }
    },
    "media": [
      {
        "id": "04735ecb-2e9e-4dc2-a21a-b3a005f9c9ea",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "be5b6d8d-67d4-4eed-97c8-0d4bdd613bbf",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      },
      {
        "id": "046d0ba9-f1c3-4fca-be19-4eb22b6292bc",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      },
      {
        "id": "efbd7919-709c-4983-b370-f39fce2625d6",
        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
        "type": "IMAGE"
      },
      {
        "id": "8ed34992-6ea1-4ca4-9ab7-8a3544e8bde5",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      },
      {
        "id": "254fc50e-65cf-4d82-82a6-95bcc44a3aca",
        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "3",
      "username": "alekz",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573112608453"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1717503159960-bf398715c19e",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "10",
      "userId": "3",
      "caption": "Words unspoken, feelings buried beneath filtered images.",
      "timestamp": 1704067800000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759"
      }
    },
    "media": [
      {
        "id": "bd59de3c-b64e-4948-bf35-4b9343b3b286",
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
        "type": "IMAGE"
      },
      {
        "id": "eb652dde-f755-458e-8fa8-e0d2ab488ad4",
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "3",
      "username": "alekz",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573112608453"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1717503159960-bf398715c19e",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "11",
      "userId": "3",
      "caption": "Caption this chaos: I call it surviving in style.",
      "timestamp": 1704067860000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb"
      }
    },
    "media": [
      {
        "id": "60d4330d-f910-4c9e-a7b5-590569bad874",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      },
      {
        "id": "b95bc36f-1d93-4cb9-9f1c-20e578e3e29b",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "bc923f87-ebf6-42e8-a43a-6cd60ed697f4",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "d8be2735-911e-4558-a61e-be07b166b589",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      },
      {
        "id": "761de5fe-bf3b-44d7-a939-05aeaf07c0e8",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "3",
      "username": "alekz",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573112608453"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1717503159960-bf398715c19e",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "12",
      "userId": "3",
      "caption": "Words unspoken, feelings buried beneath filtered images.",
      "timestamp": 1704067920000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759"
      }
    },
    "media": [
      {
        "id": "2d4c8395-bda7-4627-9af7-970b2e93b5ae",
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
        "type": "IMAGE"
      },
      {
        "id": "a8dc6ccc-dfc2-493d-98a5-5d7ba8f32340",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "e5014798-a23a-4212-af27-567ea83153e1",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "652a45e2-acdb-4081-835a-9a95d2e6e125",
        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
        "type": "IMAGE"
      },
      {
        "id": "1c0adeb8-4112-4ac1-bfbf-ed4da0960268",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "5",
      "username": "coder7",
      "auth": {
        "type": "email",
        "email": "coder7@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1534125956906-1941fd729155",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "13",
      "userId": "5",
      "caption": "Caption this chaos: I call it surviving in style.",
      "timestamp": 1704067980000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d"
      }
    },
    "media": [
      {
        "id": "e0e0e0fb-3681-4041-82e9-d45222bc333f",
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
        "type": "IMAGE"
      },
      {
        "id": "850f8246-1d96-4c38-9978-e3dd170156d4",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "4b8b19f1-96e6-42fd-84bd-4f5a0b91e2ee",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      },
      {
        "id": "3db2e6b2-5818-488e-a875-d5486b7eab17",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      },
      {
        "id": "cdc99893-f6fc-4169-8c76-28103fa9ad1b",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "3",
      "username": "alekz",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573112608453"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1717503159960-bf398715c19e",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "14",
      "userId": "3",
      "caption": "Words unspoken, feelings buried beneath filtered images.",
      "timestamp": 1704068040000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2"
      }
    },
    "media": [
      {
        "id": "dac839ad-4cb7-48c4-8680-8a39db33b871",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "ef69ca83-c507-4e49-9141-286ceddb9827",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "1d6220df-359d-49dc-bcf7-4b12721081c4",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      },
      {
        "id": "776e04cf-5436-428e-b877-8b30416ed7e0",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      },
      {
        "id": "2d2cc85a-3880-468c-99d0-5801f4727d94",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "8d4b96cf-06c1-4144-b187-01d7650b70ef",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "1",
      "username": "layla",
      "auth": {
        "type": "totp",
        "secret": "test-secret",
        "issuer": "test-issuer",
        "qrCode": "test-qr-code"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1740252117027-4275d3f84385",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "15",
      "userId": "1",
      "caption": "Silence echoes louder when you're not around to hear it.",
      "timestamp": 1704068100000,
      "photoBackground": null
    },
    "media": [],
    "comments": []
  },
  {
    "user": {
      "id": "2",
      "username": "adrianna",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573168778680"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1634567206025-8854493d5fea",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "16",
      "userId": "2",
      "caption": "Caption this chaos: I call it surviving in style.",
      "timestamp": 1704068160000,
      "photoBackground": null
    },
    "media": [],
    "comments": []
  },
  {
    "user": {
      "id": "3",
      "username": "alekz",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573112608453"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1717503159960-bf398715c19e",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "17",
      "userId": "3",
      "caption": "Caption this chaos: I call it surviving in style.",
      "timestamp": 1704068220000,
      "photoBackground": null
    },
    "media": [],
    "comments": []
  },
  {
    "user": {
      "id": "2",
      "username": "adrianna",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573168778680"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1634567206025-8854493d5fea",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "18",
      "userId": "2",
      "caption": "Every like a hit, every comment a shot of dopamine.",
      "timestamp": 1704068280000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e"
      }
    },
    "media": [
      {
        "id": "0fd176b2-9440-4e51-9faf-d322feeb4e56",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      },
      {
        "id": "ecff5f1c-413f-46ce-b838-56b8bbdae9fa",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "2",
      "username": "adrianna",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573168778680"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1634567206025-8854493d5fea",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "19",
      "userId": "2",
      "caption": "Woke up tired of pretending I'm okay to the world.",
      "timestamp": 1704068340000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f"
      }
    },
    "media": [
      {
        "id": "308f2855-f14e-4f4e-bfe0-8e8a3f1199e6",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      },
      {
        "id": "77175658-a7ab-4490-8154-d47c90a47357",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "8e3631f2-5e1e-4742-84fa-bbccc230adfb",
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
        "type": "IMAGE"
      },
      {
        "id": "2d1e5779-39ee-426e-bed9-03c9f2a26392",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "968058ed-86ff-4a94-b9f1-c85fff1918ca",
        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
        "type": "IMAGE"
      },
      {
        "id": "ab19dc3e-04d9-4e47-9db3-ec684a007a53",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      },
      {
        "id": "c0a6cf26-7728-43ff-b1c7-616f5a030c9b",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "4",
      "username": "lana",
      "auth": {
        "type": "email",
        "email": "lana@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1620307813776-d11c11723100",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "20",
      "userId": "4",
      "caption": "Wrapped in moonlight, hiding from the truth I never speak.",
      "timestamp": 1704068400000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809"
      }
    },
    "media": [
      {
        "id": "23554e8e-8fab-41ef-8b50-a62e51eb2d20",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "582c1380-7c32-49ef-93dd-15a7b6f53da9",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      },
      {
        "id": "85f17167-dcb4-4454-b3bb-a8176f0c47e2",
        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
        "type": "IMAGE"
      },
      {
        "id": "90f242b5-b62f-4f04-982c-d8f09f1ab94a",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "74815846-828a-44ef-b7be-41d29e9a469b",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      },
      {
        "id": "79f81931-83f4-493d-be1e-2897397399f1",
        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "3",
      "username": "alekz",
      "auth": {
        "type": "phoneNumber",
        "phoneNumber": "573112608453"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1717503159960-bf398715c19e",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "21",
      "userId": "3",
      "caption": "Silence echoes louder when you're not around to hear it.",
      "timestamp": 1704068460000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb"
      }
    },
    "media": [
      {
        "id": "59247f74-a99d-4590-b188-590255fa98ec",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      },
      {
        "id": "f1b04aeb-cdbe-47fb-8911-e132fa86f241",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      },
      {
        "id": "87e6f99c-cd46-454d-b615-7efd5c9d0a57",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      },
      {
        "id": "463b786a-687c-425c-9f3c-fba717443fbc",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "4",
      "username": "lana",
      "auth": {
        "type": "email",
        "email": "lana@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1620307813776-d11c11723100",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "22",
      "userId": "4",
      "caption": "Lost in the rhythm, dancing with my thoughts under neon lights.",
      "timestamp": 1704068520000,
      "photoBackground": null
    },
    "media": [],
    "comments": []
  },
  {
    "user": {
      "id": "1",
      "username": "layla",
      "auth": {
        "type": "totp",
        "secret": "test-secret",
        "issuer": "test-issuer",
        "qrCode": "test-qr-code"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1740252117027-4275d3f84385",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "23",
      "userId": "1",
      "caption": "Caption this chaos: I call it surviving in style.",
      "timestamp": 1704068580000,
      "photoBackground": null
    },
    "media": [],
    "comments": []
  },
  {
    "user": {
      "id": "1",
      "username": "layla",
      "auth": {
        "type": "totp",
        "secret": "test-secret",
        "issuer": "test-issuer",
        "qrCode": "test-qr-code"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1740252117027-4275d3f84385",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "24",
      "userId": "1",
      "caption": "Woke up tired of pretending I'm okay to the world.",
      "timestamp": 1704068640000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d"
      }
    },
    "media": [
      {
        "id": "8c6e2253-5c72-49c3-8964-927f7816b3a7",
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
        "type": "IMAGE"
      },
      {
        "id": "b3529797-66f0-4ab7-99c8-aa0c900fa205",
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
        "type": "IMAGE"
      },
      {
        "id": "d29c1262-eeeb-4bba-a7d7-4585382d8536",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      },
      {
        "id": "e63ee1e7-ce74-4add-af6e-9437757dffb1",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      },
      {
        "id": "a6fd8bb8-cd2a-466f-a80f-7fa25b526fff",
        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
        "type": "IMAGE"
      },
      {
        "id": "28c2e87c-a8ae-4c91-931c-bdbf53508db3",
        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
        "type": "IMAGE"
      },
      {
        "id": "822e802e-6ac3-46d0-a16e-e8a3e48d7e61",
        "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
        "type": "IMAGE"
      },
      {
        "id": "ceec7c0b-9f22-41dd-af6a-ca40afb317b4",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      }
    ],
    "comments": []
  },
  {
    "user": {
      "id": "4",
      "username": "lana",
      "auth": {
        "type": "email",
        "email": "lana@thedomain.com"
      },
      "userAvatarUrl": "https://images.unsplash.com/photo-1620307813776-d11c11723100",
      "createdAt": 1722870000000
    },
    "post": {
      "id": "25",
      "userId": "4",
      "caption": "I post, therefore I am... or at least I exist here.",
      "timestamp": 1704068700000,
      "photoBackground": {
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085"
      }
    },
    "media": [
      {
        "id": "c8624e0b-5538-4fe9-b1ab-cb7ce454950a",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      },
      {
        "id": "480368f7-64e9-4e90-9334-44c4c9a19c91",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      },
      {
        "id": "93ebd133-8ed7-452a-9843-9754fcd0b6ad",
        "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
        "type": "IMAGE"
      },
      {
        "id": "4d68bdae-9e22-420d-b7b6-57ead2134cd2",
        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
        "type": "IMAGE"
      },
      {
        "id": "3e464139-baf5-4e7c-ba4d-66e720eb0e0c",
        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
        "type": "IMAGE"
      },
      {
        "id": "11c223eb-bd86-49b9-b972-79bdeea8f3e8",
        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
        "type": "IMAGE"
      },
      {
        "id": "8995646c-4d54-441c-92b4-0d624743321a",
        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
        "type": "IMAGE"
      },
      {
        "id": "891915bc-d004-4903-8546-da33c2a4ff58",
        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
        "type": "IMAGE"
      }
    ],
    "comments": []
  }
]"""


val fakedPosts = getSerializer().decodeFromString(ListSerializer(PostDetail.serializer()), postsJson).toMutableList()

fun getFakedPostList(): List<Post> = fakedPosts.map { it.post }

fun getFakedUserPosts(): List<UserPost> = fakedPosts.map { UserPost(it.user, it.post) }

//fun getFakedUsers(): List<User> = fakedPosts.map { it.user }
fun getFakedUsers(): List<EntityIn.FeedUser> = emptyList()

fun getFakedUserPostByPostId(postId: String): UserPost? {
    val mapElement = fakedPosts.find { it.post.id == postId }
    return mapElement?.let { UserPost(it.user, it.post) }
}

fun getFakedPostDetailByPostId(postId: String) =
    fakedPosts.find { it.post.id == postId }

//fun setCool(userId: String, postId: String, state: CoolState): Boolean {
//    val index = fakedPosts.indexOfFirst { it.post.id == postId }
//    if (index == -1) return false
//
//    val postDetail = fakedPosts[index]
//    val currentCoolStates = postDetail.post.userCoolStates
//
//    val updatedCoolStates = when (state) {
//        CoolState.UNSPECIFIED -> currentCoolStates.filterNot { it.userId == userId }
//        else -> {
//            val exists = currentCoolStates.any { it.userId == userId }
//            if (exists) {
//                currentCoolStates.map {
//                    if (it.userId == userId) it.copy(state = state) else it
//                }
//            } else {
//                currentCoolStates + UserCoolState(userId, state)
//            }
//        }
//    }
//
//    fakedPosts[index] = postDetail.copy(
//        post = postDetail.post.copy(userCoolStates = updatedCoolStates)
//    )
//
//    return true
//}

fun setCool(userId: String, postId: String, state: CoolState?): Boolean {
    val index = fakedPosts.indexOfFirst { it.post.id == postId }
    if (index == -1) return false

    val postDetail = fakedPosts[index]
    val currentStates = postDetail.post.userCoolStates.toMutableList()
    val existing = currentStates.find { it.userId == userId }

    val newStates = when {
        // 💥 Si se pasa un estado explícito → imponerlo directamente
        state != null -> {
            if (state == CoolState.UNSPECIFIED) {
                currentStates.filterNot { it.userId == userId }
            } else {
                val exists = currentStates.any { it.userId == userId }
                if (exists) {
                    currentStates.map {
                        if (it.userId == userId) it.copy(state = state) else it
                    }
                } else {
                    currentStates + UserCoolState(userId, state)
                }
            }
        }

        // ⚙️ Si no se pasó estado (null) → seguir el ciclo normal
        existing == null -> {
            currentStates + UserCoolState(userId, CoolState.COOL)
        }
        existing.state == CoolState.COOL -> {
            currentStates.map {
                if (it.userId == userId) it.copy(state = CoolState.NOT_COOL) else it
            }
        }
        existing.state == CoolState.NOT_COOL -> {
            currentStates.filterNot { it.userId == userId }
        }
        else -> currentStates
    }

    fakedPosts[index] = postDetail.copy(
        post = postDetail.post.copy(userCoolStates = newStates)
    )

    return true
}


