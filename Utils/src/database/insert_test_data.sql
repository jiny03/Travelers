
INSERT INTO User (userID, username, password, firstName, lastName, lastLoginTime)
VALUES (1, 'user1', 'pass1', 'first1', 'last1', '2025-04-10 10:00:00');
INSERT INTO User (userID, username, password, firstName, lastName, lastLoginTime)
VALUES (2, 'user2', 'pass2', 'first2', 'last2', '2025-04-11 15:30:00');

INSERT INTO Group_ (groupID, groupName, creatorID)
VALUES (1, 'group1', 1);
INSERT INTO Group_ (groupID, groupName, creatorID)
VALUES (2, 'group2', 2);

INSERT INTO User_Group (userID, groupID)
VALUES (1, 1);
INSERT INTO User_Group (userID, groupID)
VALUES (2, 1);

INSERT INTO TravelPlan (travelPlanID, groupID, ownerID, planTitle, planDescription, dateCreated, finalizedStatus)
VALUES (1, 1, 1, 'TravelPlan1', 'plan1Description', '2025-04-01 09:00:00', 0);
INSERT INTO TravelPlan (travelPlanID, groupID, ownerID, planTitle, planDescription, dateCreated, finalizedStatus)
VALUES (2, 2, 2, 'TravelPlan2', 'plan2Description', '2025-04-05 14:00:00', 1);

INSERT INTO Location (locationID, travelPlanID, address, startDate, endDate, weatherInfo, costEstimate)
VALUES (1, 1, 'Location1', '2025-06-15', '2025-06-20', 'Sunny, 85°F', 1200.50);
INSERT INTO Location (locationID, travelPlanID, address, startDate, endDate, weatherInfo, costEstimate)
VALUES (2, 2, 'Location2', '2025-12-10', '2025-12-15', 'Snowy, 28°F', 1500);

INSERT INTO Activity (activityID, locationID, activityName, activityDescription, estimatedCost)
VALUES (1, 1, 'Activity1', 'activityDescription1', 75.00);
INSERT INTO Activity (activityID, locationID, activityName, activityDescription, estimatedCost)
VALUES (2, 2, 'Activity2', 'activityDescription2', 120.00);

INSERT INTO Comment (commentID, travelPlanID, userID, commentText, commentDate, targetField)
VALUES (1, 1, 2, 'commentText1', '2025-04-02 10:15:00', 'targetField1');
INSERT INTO Comment (commentID, travelPlanID, userID, commentText, commentDate, targetField)
VALUES (2, 2, 1, 'commentText2', '2025-04-06 16:30:00', 'targetField2');

INSERT INTO Poll (pollID, creatorID, travelPlanID, pollTitle, pollDescription, creationDate, endDate, isActive)
VALUES (1, 1, 1, 'Poll1', 'pollDescription1', '2025-04-03 11:00:00', '2025-04-10 11:00:00', 1);
INSERT INTO Poll (pollID, creatorID, travelPlanID, pollTitle, pollDescription, creationDate, endDate, isActive)
VALUES (2, 2, 2, 'Poll2', 'pollDescription1', '2025-04-07 13:00:00', '2025-04-14 13:00:00', 1);

INSERT INTO PollOption (optionID, pollID, optionText, relatedItemID, relatedItemType)
VALUES (1, 1, 'pollOptionText1', 1, 'relatedItemType1');
INSERT INTO PollOption (optionID, pollID, optionText, relatedItemID, relatedItemType)
VALUES (2, 1, 'pollOptionText2', NULL, 'relatedItemType2');

-- Note: There seems to be a reference to optionID 3 in the Vote table that's not defined in the original data
-- Adding this missing option
INSERT INTO PollOption (optionID, pollID, optionText, relatedItemID, relatedItemType)
VALUES (3, 2, 'pollOptionText3', NULL, 'relatedItemType3');

INSERT INTO Vote (voteID, pollID, optionID, userID, voteDate)
VALUES (1, 1, 1, 1, '2025-04-04 09:30:00');
INSERT INTO Vote (voteID, pollID, optionID, userID, voteDate)
VALUES (2, 2, 3, 2, '2025-04-08 14:45:00');

INSERT INTO Friendship (userID1, userID2, friendshipStatus, requestDate)
VALUES (1, 2, 'ACCEPTED', '2025-04-01 08:00:00');
INSERT INTO Friendship (userID1, userID2, friendshipStatus, requestDate)
VALUES (2, 1, 'ACCEPTED', '2025-04-01 08:05:00');