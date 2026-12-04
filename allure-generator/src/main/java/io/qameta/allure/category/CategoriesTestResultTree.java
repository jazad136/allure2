package io.qameta.allure.category;
/*
 *  Copyright 2016-2024 Qameta Software Inc
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */


import io.qameta.allure.entity.TestResult;
import io.qameta.allure.tree.AbstractTree;
import io.qameta.allure.tree.TestResultGroupFactory;
import io.qameta.allure.tree.TestResultLeafFactory;
import io.qameta.allure.tree.TestResultTree;
import io.qameta.allure.tree.TestResultTreeGroup;
import io.qameta.allure.tree.TestResultTreeLeaf;
import io.qameta.allure.tree.TreeClassifier;
import io.qameta.allure.tree.TreeGroupFactory;
import io.qameta.allure.tree.TreeLayer;
import io.qameta.allure.tree.TreeLeaf;
import io.qameta.allure.tree.TreeLeafFactory;
import static io.qameta.allure.tree.TreeUtils.createGroupUid;

import java.util.List;
import java.util.stream.Stream;

/**
 * @author charlie (Dmitry Baev).
 */
public class CategoriesTestResultTree extends AbstractTree<TestResult, TestResultTreeGroup, TestResultTreeLeaf> {
    TestResultTree y;
    public CategoriesTestResultTree(final String name, final TreeClassifier<TestResult> treeClassifier) {
        this(name, treeClassifier, new TestResultGroupFactory(), new TestResultLeafFactory());
    
    }

    public CategoriesTestResultTree(final String name, final TreeClassifier<TestResult> treeClassifier,
                          final TreeGroupFactory<TestResult, TestResultTreeGroup> groupFactory,
                          final TreeLeafFactory<TestResult, TestResultTreeGroup, TestResultTreeLeaf> leafFactory) {
        super(new TestResultTreeGroup(createGroupUid(null, name), name),
                treeClassifier, groupFactory, leafFactory);
    }

    public String getUid() {
        return root.getUid();
    }

    @Override
    protected Class<TestResultTreeGroup> getRootType() {
        return TestResultTreeGroup.class;
    }

    @Override
    protected Stream<TestResultTreeGroup> getEndNodes(TestResult item, TestResultTreeGroup node, List<TreeLayer> classifiers, int index) {
//        if (index >= classifiers.size()) {
//            return Stream.of(node);
//        }
//        final TreeLayer layer = classifiers.get(index);
//        return layer.getGroupNames().stream()
//            .flatMap(name -> {
//                // @formatter:off
//                final S child = node.findNodeOfType(name, getRootType())
//                    .orElseGet(() -> {
//                        final S created = groupFactory.create(node, name, item);
//                        node.addChild(created);
//                        return created;
//                    });
//                // @formatter:on
//                return getEndNodes(item, child, classifiers, index + 1);
//            });
        if (index >= classifiers.size()) {
            return Stream.of(node);
        }
        final TreeLayer layer = classifiers.get(index);
        return layer.getGroupNames().stream()
            .flatMap(name -> { 
               final TestResultTreeGroup child = node.findNodeOfType(name, getRootType())
                    .orElseGet(() -> { 
                        final TestResultTreeGroup created = getGroupFactory().create(node, name, item);
                        node.addChild(created);
                        return created;
                    });
               return getEndNodes(item, child, classifiers, index+1);
            });
//        return super.getEndNodes(item, node, classifiers, index); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    
    @Override
    public void add(TestResult item) {
//        getEndNodes(item, root, treeClassifier.classify(item), 0)
//                .forEach(node -> {
//                    final TreeLeaf leafNode = leafFactory.create(node, item);
//                    node.addChild(leafNode);
//                });
        getEndNodes(item, root, getTreeClassifier().classify(item), 0)
                .forEach(node -> {
                    final TreeLeaf leafNode = getLeafFactory().create(node, item);
                    node.addChild(leafNode);
                });
        super.add(item); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
}
